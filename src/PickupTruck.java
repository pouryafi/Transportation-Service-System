class PickupTruck extends Car {
    public PickupTruck(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, 200,locX,locY);
    }

    @Override
    public String getCarType() {
        return "Pickup Truck";
    }
}