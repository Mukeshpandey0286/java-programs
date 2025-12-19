package OOPS_Conceept.composition;

// Class Engine
class Engine {
    private String type;

    public Engine(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

// Class Car that uses Engine, illustrating composition
class Car {
    private String model;
    private Engine engine;  // Car has an Engine

    public Car(String model, String engineType) {
        this.model = model;
        this.engine = new Engine(engineType);  // Composition: Engine is part of Car
    }

    public void showDetails() {
        System.out.println("Car Model: " + model + ", Engine Type: " + engine.getType());
    }
}

// Main class to demonstrate composition
public class first {
    public static void main(String[] args) {
        Car car = new Car("Tesla Model S", "Electric");
        car.showDetails();  // Output: Car Model: Tesla Model S, Engine Type: Electric
    }
}

