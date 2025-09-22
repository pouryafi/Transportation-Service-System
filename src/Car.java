
abstract class Car {
    private String carModel;
    private String licensePlate;
    private String status;
    private int maxLoad;
    private User driver;
    private int locX;
    private int locY;

    public Car(String carModel, String licensePlate, int maxLoad,int locX,int locY) {
        this.carModel = carModel;
        this.licensePlate = licensePlate;
        this.maxLoad = maxLoad;
        this.status = "Available";
        this.driver = null;
        setLocX(locX);
        setLocY(locY);
    }
    public String getCarModel() {
        return carModel;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getMaxLoad() {
        return maxLoad;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    public abstract String getCarType();
    public void setLocX(int locX) {
            this.locX = locX;
    }

    public void setLocY(int locY) {
            this.locY = locY;
    }

    public int getLocX() {
        return locX;
    }

    public int getLocY() {
        return locY;
    }
}

