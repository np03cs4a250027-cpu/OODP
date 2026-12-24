public class Task6 {

	public static void main(String[] args) {
		Rectangle r = new Rectangle("Blue",11,12);
		Square s = new Square ("Red",10,10);
		System.out.println("Color of Rectangle: "+r.color);
		System.out.println("Color of Square: "+s.color);
		
		r.printArea();
		s.printArea();

	}

}

class Shape{
	String color;
	Shape(String color){
		this.color=color;
	}
	void printArea() {
		System.out.println("Area");
	}
}

class Rectangle extends Shape{
	int length, width;
	
	Rectangle(String color, int length, int width){
		super (color);
		this.length= length;
		this.width=width;
	}
	
 void printArea() {
	int area = length * width;
	 System.out.println("Area of Rectangle: "+ area);
	}
}

class Square extends Shape{
	int length, width;
	
	Square(String color, int length, int width){
		super (color);
		this.length= length;
		this.width=width;
	}
	
 void printArea() {
	int area = length * width;
	 System.out.println("Area of Square: "+ area);
	}
}

