
public class Task8 {
    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        v.start();
    }
}

final class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

//class Car extends Vehicle {}
