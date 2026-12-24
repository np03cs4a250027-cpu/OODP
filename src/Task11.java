
public class Task11 {

    public static void main(String[] args) {

        
        Circles c = new Circles(5);

        
        System.out.println("Area: " + c.calculateArea());
        System.out.println("Perimeter: " + c.calculatePerimeter());

        
        Rectangles r = new Rectangles(10, 5);

       
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Perimeter: " + r.calculatePerimeter());
    }
}

interface Shapes {
    double calculateArea();
    double calculatePerimeter();
}

class Circles implements Shapes {

    double radius;

    Circles(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangles implements Shapes {

    double length, width;

    Rectangles(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}
