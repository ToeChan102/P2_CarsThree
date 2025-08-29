// Module 2 - Lab 2
// Name: Lauren Lopez
// Date: 9/22/24
// Class: Programming II

public class Car {
    String brand = "";
    String model = "";
    int year = 0;
    double mileage = 0.0;

    public Car(String brand, String model, int year, double mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
    }

    public Car(){
        this.brand = "";
        this.model = "";
        this.year = 0;
        this.mileage = 0.0;
    }

  //Setters and Getters
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    public double getMileage(){
        return mileage;
    }

    public void setMake(String brand){
        this.brand = brand;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setYear(int year){
        this.year = year;
    }

    public void setMileage(double mileage){
        this.mileage = mileage;
    }

  //Additional Methods
    public void drive(double miles){
        mileage += miles;
    }

    public String printInfo(){
        String print = "\n";
        print += "Brand: " + brand + "\n";
        print += "Model: " + model + "\n";
        print += "Year: " + year + "\n";
        print += "Mileage: " + mileage + "\n";
        //This was modeled after an in-class program I made
        return print;
    }
}
