// Module 2 - Lab 2
// Name: Lauren Lopez
// Date: 9/22/24
// Class: Programming II

import java.util.Scanner;
public class Driver {
    public static void main(String[] args){
        String brand = "";
        String model = "";
        int year = 0;
        double mileage = 0.0;
        double newMiles = 0.0;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the brand of your car");
        System.out.print("Enter: ");
        brand = input.nextLine();
        System.out.println("Enter the model of your car");
        System.out.print("Enter: ");
        model = input.nextLine();
        System.out.println("Enter the year of your car");
        System.out.print("Enter: ");
        year = input.nextInt();
        System.out.println("Enter the current mileage of your car");
        System.out.print("Enter: ");
        mileage = input.nextDouble();


        Car userCar = new Car(brand, model, year, mileage);
        System.out.println(userCar.printInfo());

        System.out.println("Enter how many miles you wish to drive");
        System.out.print("Enter: ");
        newMiles = input.nextDouble();

        userCar.drive(newMiles);
        System.out.println("New Mileage: " + userCar.getMileage());

        input.close();
    }
}
