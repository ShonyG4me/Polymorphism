public class Truck implements Vehicle {

    private String type;
    private int week;
    static final double weeklyRate = 500.0;

    //cons
    public Truck() {
    }

    public Truck(String type, int week) {
        sitType(type);
        sitWeek(week);
    }

    //getter & sitter type
    public String getType() {
        return type;
    }

    public void sitType(String type) {
        this.type = type;
    }

    //getter & sitter week
    public int getWeek() {
        return week;
    }

    public void sitWeek(int week) {
        this.week = week;
    }

    //Method
    public double calculateRentalCost() {
        return getWeek() * weeklyRate;
    }

    ;

    public void displayDetails() {
        System.out.println("Truck type: " +getType());
        System.out.println("weekly Rental Rate: $" + weeklyRate);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }

    ;
}
