class Travel {
    private Car car;
    private User user;
    private int startX;
    private int startY;
    private int destinationX;
    private int destinationY;
    private double cost;
    private DateTime dateTime;

    public Travel(Car car, User user, int startX, int startY, int destinationX, int destinationY,DateTime dateTime) {
        this.car = car;
        this.user = user;
        this.startX = startX;
        this.startY = startY;
        this.destinationX = destinationX;
        this.destinationY = destinationY;
        this.cost = calculateCost();
        this.dateTime = dateTime;
         }

    // Getters and setters
    public Car getCar() {
        return car;
    }

    public User getUser() {
        return user;
    }

    public double getCost() {
        return cost;
    }

    public DateTime getDateTime() {
        return dateTime;
    }

    private double calculateCost() {
        double distance = Math.sqrt(Math.pow(destinationX - startX, 2) + Math.pow(destinationY - startY, 2));
        return 1000 * distance;
    }
}
