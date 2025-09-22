import java.time.LocalDateTime;
import java.time.Month;

public class Main {
    public static void main(String[] args) {
        // Create 2 date,time for travel and now time and insurance date
        DateTime now = new DateTime(2023,7,10,11,12);
        DateTime time1 = new DateTime(2023,7,11,11,12);
        DateTime  time2 = new DateTime(2023,7,20,11,12);
        DateTime  time3 = new DateTime(2023,9,20,11,12);

        // Create a service instance
        Service service = new Service();

        // Create some users
        User user1 = new User("abbas", 0, 0, "09130540432");
        User user2 = new User("akbar", 5, 5, "09130540432");

        // Create some cars
        Car car1 = new PassengerCar("Toyota", "pelak1", 1, 1);
        Car car2 = new MotorWithChest("Honda", "pelak2",2, 2);

        // Add available cars to the service
        service.addAvailableCar(car1);
        service.addAvailableCar(car2);

        // Find the closest car for user1
        Car closestCar = service.findClosestCar(user1);
        if (closestCar != null) {
            System.out.println("Closest car to " + user1.getName() + ": " + closestCar.getCarModel());
        } else {
            System.out.println("No available cars found.");
        }

        // Load cargo into car2
        Load load = new Load(false, 10, 50.0);
        service.loadCargo(car2, load, user2);

        // Transfer user1 using car1
        service.transferPassenger(car1, user1);

        // Initiate a travel for user1 using car1
        Travel travel = service.initiateTravel(car1, user1, 10, 10,time1,now);
        if (travel != null) {
            double travelCost = service.calculateTravelCost(travel);
            System.out.println("Travel cost for " + user1.getName() + ": " + travelCost);
        }

        System.out.println(user1.getName() +" travels in ");
        time1.show();

        // Initiate a travel for user2 using car2
        Travel travel2 = service.initiateTravel(car2, user2, 10, 10,time2,now);
        if (travel != null) {
            double travelCost = service.calculateTravelCost(travel);
            System.out.println("Travel cost for " + user2.getName() + ": " + travelCost);
        }

        System.out.println(user2.getName() +" travels in ");
        time2.show();

        // Insure car2
        Insurance insurance = new Insurance(time3);
        insurance.insureCar(car2);

        // Handle an accident for car2
        BankAccount driverAccount = new BankAccount();
        driverAccount.transaction(100.0);
       insurance.handleAccident(car2, 5000.0, driverAccount,now);

        // Generate a monthly report for June
        service.generateMonthlyReport(now);

        // Get the system bank account balance
        double systemBalance = service.getSystemBankAccountBalance();
        System.out.println("System Bank Account Balance: " + systemBalance);
    }

}