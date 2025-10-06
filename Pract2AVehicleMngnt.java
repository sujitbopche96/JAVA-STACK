// Base class Vehicle
class Vehicle {
    String brand;
    String model;

    // Constructor
    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Method to display basic info
    void displayInfo() {
        System.out.println("Brand: " + brand + ", Model: " + model);
    }
}

// Derived class Car
class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, String model, int numberOfDoors) {
        super(brand, model); // Call Vehicle constructor
        this.numberOfDoors = numberOfDoors;
    }

    // Override displayInfo to include numberOfDoors
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Derived class MotorCycle
class MotorCycle extends Vehicle {
    boolean hasCarrier;

    MotorCycle(String brand, String model, boolean hasCarrier) {
        super(brand, model);
        this.hasCarrier = hasCarrier;
    }

    // Override displayInfo to include hasCarrier
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Has Carrier: " + hasCarrier);
    }
}

// Main class
public class Pract2AVehicleMngnt {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("GenericBrand", "ModelX");
        Car c1 = new Car("Toyota", "Corolla", 4);
        MotorCycle m1 = new MotorCycle("Honda", "CBR", true);

        System.out.println("Vehicle Info:");
        v1.displayInfo();
        System.out.println("\nCar Info:");
        c1.displayInfo();
        System.out.println("\nMotorCycle Info:");
        m1.displayInfo();
    }
}
