import java.util.ArrayList;
import java.util.List;
class Service {
    private static final double DISCOUNT_PERCENTAGE = 20.0;
    private static final double PASSENGER_TRAVEL_DEPOSIT_PERCENTAGE = 0.2;
    private static final double LOAD_TRAVEL_DEPOSIT_PERCENTAGE = 0.1;

    private List<UserTravelCount> userTravelCounts;
    private int totalTravels;
    private int travelsWithLoad;
    private int passengerTravels;
    private int highTravelUsers;
    private BankAccount systemBankAccount;
    private List<Car> availableCars;

    public Service() {
        userTravelCounts = new ArrayList<>();
        totalTravels = 0;
        travelsWithLoad = 0;
        passengerTravels = 0;
        highTravelUsers = 0;
        systemBankAccount = new BankAccount();
        availableCars = new ArrayList<>();
    }

    public void loadCargo(Car car, Load load, User user) {
        try {
            if (car.getMaxLoad() >= load.getWeight()) {
                System.out.println("Load successfully loaded into " + car.getCarModel());

            } else {
                System.out.println("Load exceeds the capacity of " + car.getCarModel());

            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void transferPassenger(Car car, User user) {
        if (car instanceof PassengerCar) {
            System.out.println(user.getName() + " is traveling in " + car.getCarModel());

        } else {
            System.out.println(car.getCarModel() + " is not suitable for passenger transfer");

        }
    }

    public Travel initiateTravel(Car car, User user, int destinationX, int destinationY, DateTime dateTime , DateTime now) {
        try {
            if (car.getStatus().equals("Available")) {
                Travel travel = new Travel(car, user, user.getX(), user.getY(), destinationX, destinationY,dateTime);
                car.setStatus("In Service");


                if (now.getMonth()==dateTime.getMonth()) {
                    UserTravelCount userCount = getUserTravelCount(user);
                    if (userCount != null) {
                        userCount.incrementCount();
                    } else {
                        userCount = new UserTravelCount(user, 1);
                        userTravelCounts.add(userCount);
                    }
                }

                totalTravels++;

                if (car.getMaxLoad() > 0) {
                    travelsWithLoad++;
                }

                if (car instanceof PassengerCar) {
                    passengerTravels++;
                    double passengerTravelDeposit = travel.getCost() * PASSENGER_TRAVEL_DEPOSIT_PERCENTAGE;
                    double driverPayment = travel.getCost() - passengerTravelDeposit;

                    user.deposit(passengerTravelDeposit);
                    systemBankAccount.transaction(driverPayment);
                } else {
                    double loadTravelDeposit = travel.getCost() * LOAD_TRAVEL_DEPOSIT_PERCENTAGE;
                    double driverPayment = travel.getCost() - loadTravelDeposit;

                    user.deposit(loadTravelDeposit);
                    systemBankAccount.transaction(driverPayment);
                }

                System.out.println("Travel initiated in " + car.getCarModel() + " for " + user.getName());

                return travel;
            } else {
                System.out.println("Car is not available for travel");

                return null;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public double calculateTravelCost(Travel travel) {
        double cost = travel.getCost();
        User user = travel.getUser();
        DateTime dateTime =  travel.getDateTime();
        if (user.isHighTravelUser) {
            double discount = cost * DISCOUNT_PERCENTAGE / 100.0;
            return cost - discount;
        } else {
            return cost;
        }
    }

    public void generateMonthlyReport(DateTime month) {
        int totalHighTravelUsers = 0;
        for (UserTravelCount userCount : userTravelCounts) {
            User user = userCount.getUser();
            int travelCount = userCount.getCount();
            if (user.isHighTravelUser) {
                highTravelUsers++;
                totalHighTravelUsers++;
            }
        }
        System.out.println("Monthly Report for " + month.showMonth());
        System.out.println("Number of Travels: " + totalTravels);
        System.out.println("Number of Travels with Load: " + travelsWithLoad);
        System.out.println("Number of Passenger Travels: " + passengerTravels);
        System.out.println("Number of High Travel Users: " + totalHighTravelUsers);
    }

    public double getSystemBankAccountBalance() {
        return systemBankAccount.getBalance();
    }

    public void addAvailableCar(Car car) {
        availableCars.add(car);
    }

    public Car findClosestCar(User user) {
        Car closestCar = null;
        double minDistance = Double.MAX_VALUE;

        for (Car car : availableCars) {
            double distance = calculateDistance(user.getX(), user.getY(), car.getLocX(), car.getLocY());
            if (distance < minDistance) {
                minDistance = distance;
                closestCar = car;
            }
        }

        return closestCar;
    }

    private double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    private UserTravelCount getUserTravelCount(User user) {
        for (UserTravelCount userCount : userTravelCounts) {
            if (userCount.getUser().equals(user)) {
                return userCount;
            }
        }
        return null;
    }

    private class UserTravelCount {
        private User user;
        private int count;

        public UserTravelCount(User user, int count) {
            this.user = user;
            this.count = count;
        }

        public User getUser() {
            return user;
        }

        public int getCount() {
            return count;
        }

        public void incrementCount() {
            count++;
        }
    }
}
