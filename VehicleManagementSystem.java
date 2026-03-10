abstract class Vehicle {

private String brand;
private int speed;

public Vehicle(String brand) {
    this.brand = brand;
    this.speed = 0;
}

public String getBrand() {
    return brand;
}

public int getSpeed() {
    return speed;
}

public void setSpeed(int speed) {
    this.speed = speed;
}


abstract void start();

// Method Overloading (Compile-time Polymorphism)
void accelerate(int value) {
    speed = speed + value;
    System.out.println("Current Speed : " + speed);
}

}

class Car extends Vehicle {

public Car(String brand) {
    super(brand);
}

@Override
void start() {
    System.out.println("Vehicle started successfully");
}

}

public class VehicleManagementSystem {

public static void main(String[] args) {

    Car car = new Car("Maruti Suzuki");

    System.out.println("Company : " + car.getBrand());

    car.setSpeed(45);
    System.out.println("Initial Speed : " + car.getSpeed());

    car.start();

    car.accelerate(8);
    car.accelerate(15);
}

}
