class User {
    private final String name;
    private final int x;
    private final int y;
    private String phoneNumber;
    private int travelCount;
    public boolean isHighTravelUser ;
    public User(String name, int x, int y, String phoneNumber) {
        this.name = name;
        this.x = x;
        this.y = y;
        setPhoneNumber(phoneNumber);
        this.travelCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.matches("\\d{11}")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Invalid phone number format. Must be a 11-digit number.");
        }
    }
    public void isHighTravelUser() {
       if(travelCount > 5 ){
           isHighTravelUser=true;
       }else isHighTravelUser=false;
    }
    public void deposit(double amount) {
        System.out.println("Deposit: " + amount + " to the bank account of " + name);
    }
}