public class Task10 {
    public static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();

        System.out.println("Car Details");
        System.out.println("Fuel Efficiency: " +
                           car.fuelEfficiency() + " km/l");
        System.out.println("Top Speed: " +
                           car.topSpeed() + " km/h");

        System.out.println();

        System.out.println("Bike Details");
        System.out.println("Fuel Efficiency: " +
                           bike.fuelEfficiency() + " km/l");
        System.out.println("Top Speed: " +
                           bike.topSpeed() + " km/h");
    }
}

abstract class Vehicles {
    abstract double fuelEfficiency();
    abstract int topSpeed();
}
class Car extends Vehicles {
    @Override
    double fuelEfficiency() {
        return 18.5;
    }
    @Override
    int topSpeed() {
        return 220;
    }
}
class Bike extends Vehicles {
    @Override
    double fuelEfficiency() {
        return 55.0;
    }
    @Override
    int topSpeed() {
        return 120;
    }
}