class MotorWithoutChest extends Car {
    public MotorWithoutChest(String carModel, String licensePlate,int locX,int locY) {
        super(carModel, licensePlate, 20,locX,locY);
    }

    @Override
    public String getCarType() {
        return "Motor Without Chest";
    }
}