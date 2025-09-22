class DateTime {
    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;
    public DateTime (int year, int month, int day, int hour, int minute) {
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.minute = minute;
    }
    public int getYear() {
        return year;
    }
    public int getMonth() {
        return month;
    }
    public int getDay() {
        return day;
    }
    public int getHour() {
        return hour;
    }
    public int getMinute() {
        return minute;
    }
    public void show (){
        System.out.println(getYear()+","+getMonth()+","+getDay()+ " "+ getHour()+":"+getMinute());
    }
    public String showMonth (){
                if (getMonth() < 1 || getMonth() > 12) {
                    throw new IllegalArgumentException("Invalid month number. Must be between 1 and 12.");
                }
                switch (getMonth()) {
                    case 1:
                        return "January";
                    case 2:
                        return "February";
                    case 3:
                        return "March";
                    case 4:
                        return "April";
                    case 5:
                        return "May";
                    case 6:
                        return "June";
                    case 7:
                        return "July";
                    case 8:
                        return "August";
                    case 9:
                        return "September";
                    case 10:
                        return "October";
                    case 11:
                        return "November";
                    case 12:
                        return "December";
                    default:
                        throw new IllegalArgumentException("Invalid month number.");
                }
            }
    }
