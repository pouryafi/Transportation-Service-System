class MotorWithChest extends Car {
    public MotorWithChest(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, 60,locX,locY);
    }

    @Override
    public String getCarType() {
        return "Motor With Chest";
    }
}
