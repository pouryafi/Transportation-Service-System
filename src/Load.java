class Load {
    private boolean breakable;
    private int weight;
    private double price;

    public Load(boolean breakable, int weight, double price) {
        this.breakable = breakable;
        setWeight(weight);
        setPrice(price);
    }
    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        if (weight >= 0) {
            this.weight = weight;
        } else {
            throw new IllegalArgumentException("Invalid weight value. Must be non-negative.");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("Invalid price value. Must be non-negative.");
        }
    }
}