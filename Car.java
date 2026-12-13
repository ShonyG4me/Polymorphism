public class Car implements Vehicle{

    private String model;
    private int day;
    static final double dailyRate = 50.0;

    //cons
    public Car() {
    }

    public Car(String model, int day) {
        this.model = model;
        this.day = day;
    }

    //getter & sitter model
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    //getter & sitter days
    public int getDay() {
        return day;
    }
    public void setDays(int day) {
        this.day = day;
    }

    //Method
    public double calculateRentalCost(){
        return getDay() * dailyRate;
    };
    public void displayDetails(){
        System.out.println("Car model: " + getModel());
        System.out.println("Daily Rental Rate: $" + dailyRate  );
        System.out.println("Rental Cost: $" + calculateRentalCost() );
    };
}
