class PassengerCar extends Car {
    public PassengerCar(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, 0,locX,locY);
    }

    @Override
    public String getCarType() {
        return "Passenger Car";
    }
}