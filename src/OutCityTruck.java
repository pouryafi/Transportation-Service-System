class OutCityTruck extends Car {
    public OutCityTruck(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, Integer.MAX_VALUE,locX,locY);
    }
    @Override
    public String getCarType() {
        return "Intercity Truck";
    }
}