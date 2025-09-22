import java.util.ArrayList;
import java.util.List;
class Insurance {
    private List<Car> insuredCars;
    BankAccount insurance;
    DateTime insuranceT;

    public Insurance(DateTime insuranceT ) {
        insuredCars = new ArrayList<>();
        insurance = new BankAccount();
        insurance.transaction(Integer.MAX_VALUE);
       this.insuranceT = insuranceT;
    }
    public void insureCar(Car car ) {
        insuredCars.add(car);
    }

    public void handleAccident(Car car, double price, BankAccount driver , DateTime now ) {
       if ((now.getYear() - insuranceT.getYear()) <= 1) {
           double money = price * 0.01;
           if (driver.getBalance() > money) {
               if (car instanceof MotorWithoutChest || car instanceof MotorWithChest || car instanceof CityTruck || car instanceof OutCityTruck) {
                   driver.transaction(-money);
                   insurance.transaction(money);
               } else System.out.println("your car is not under our support");
           } else System.out.println("out of budget");
       }else System.out.println("your insurance is expired");
    }

    public void accident(Car car, BankAccount driver, double price,DateTime now) {
        if ((now.getYear() - insuranceT.getYear()) <= 1) {
            if (car instanceof MotorWithoutChest || car instanceof MotorWithChest || car instanceof CityTruck || car instanceof OutCityTruck) {
                driver.transaction(price);
            } else {
                System.out.println("your car is not under our support");
            }
        }else System.out.println("your insurance is expired");
    }

}
