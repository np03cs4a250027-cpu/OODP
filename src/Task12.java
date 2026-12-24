
public class Task12 {

    public static void main(String[] args) {

        
        Carr c = new Carr();

        
        c.start();
        c.accelerate();
        c.brake();

       
        Truck t = new Truck();

        
        t.start();
        t.accelerate();
        t.brake();
    }
}


interface Drivable {

    void start();
    void accelerate();
    void brake();
}


class Carr implements Drivable {

    @Override
    public void start() {
        System.out.println("Car is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Car is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Car is braking");
    }
}


class Truck implements Drivable {

    @Override
    public void start() {
        System.out.println("Truck is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Truck is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Truck is braking");
    }
}
