class CityTruck extends Car {
    public CityTruck(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, 500,locX,locY);
    }
    @Override
    public String getCarType() {
        return "city Truck";
    }
}