import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //!!

        Scanner input = new Scanner(System.in);
        List<Vehicle> rentedVehicles = new ArrayList<>();
        int choice = 0;

        while (choice != 5){
            System.out.println("-------Vehicle Rental System--------");
            System.out.println("1. Rent a Car ");
            System.out.println("2. Rent a Bike ");
            System.out.println("3. Rent a Truck ");
            System.out.println("4. View Rented Vehicles ");
            System.out.println("5. Exit ");
            System.out.println("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException  e){
                System.out.println("Enter number 1-5 only !");
                choice = 0;
                continue;
            }
       switch (choice){
           case 1:
               System.out.println("Enter Car Model: ");
                String model = input.nextLine();

               System.out.println("Enter Rental Days: ");
               int days = input.nextInt();

               Vehicle car = new Car(model, days);
               rentedVehicles.add(car);
               System.out.println("--Rental Details--");
               car.displayDetails();
               break;

           case 2:
               System.out.println("Enter Bike brand : ");
               String brand = input.nextLine();

               System.out.println("Enter Rental Hours: ");
               int hours = input.nextInt();

               Vehicle bike = new Bike(brand, hours);
               rentedVehicles.add(bike);
               System.out.println("--Rental Details--");
               bike.displayDetails();

               break;

           case 3:
               System.out.println("Enter Truck Type: ");
               String type = input.nextLine();

               System.out.println("Enter Rental Weeks: ");
               int weeks = input.nextInt();

               Vehicle truck = new Truck(type, weeks);
               rentedVehicles.add(truck);
               System.out.println("--Rental Details--");
               truck.displayDetails();
               break;

           case 4:
               if (rentedVehicles.isEmpty()){
                   System.out.println("No vehiles rented ..");
               } else{
                   System.out.println("Rented Vehcles: ");
                   for (Vehicle v : rentedVehicles){
                       v.displayDetails();
                       System.out.println();
                   }
               }
               break;

           case 5:
               System.out.println("Thank you for using the Vehicle Rental System! ");
               break;

           default:
               System.out.println("Invalid choice. Enter 1-5");

       }
    } input.close();
}}