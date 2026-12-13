public class Bike implements Vehicle {

    private String brand;
    private int hour;
    static final double hourlyRate = 10.0;

    //cons
    public Bike() {
    }

    public Bike(String brand, int hour) {
        sitBrand(brand);
        sitHour(hour);
    }

    //getter & sitter brand
    public String getBrand() {
        return brand;
    }

    public void sitBrand(String brand) {
        this.brand = brand;
    }

    //getter & sitter hour
    public int getHour() {
        return hour;
    }

    public void sitHour(int hour) {
        this.hour = hour;
    }

    //Method
    public double calculateRentalCost() {
        return getHour() * hourlyRate;
    };

    public void displayDetails() {

        System.out.println("bike brand: " +getBrand());
        System.out.println("hourly Rental Rate: $" + hourlyRate);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}
