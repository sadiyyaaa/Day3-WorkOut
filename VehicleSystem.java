class Vehicle {
    String type;

    Vehicle(String type) {
        this.type = type;
    }

    void startEngine() {
        System.out.println("Vehicle engine started");
    }
}

class Car extends Vehicle {

    Car() {
        super("Car");
    }

    void startEngine() {
        System.out.println("Car engine started with key ignition");
    }
}

class Bike extends Vehicle {

    Bike() {
        super("Bike");
    }

    void startEngine() {
        System.out.println("Bike engine started with self start");
    }
}

public class VehicleSystem {
    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.startEngine();
        v2.startEngine();
    }
}
