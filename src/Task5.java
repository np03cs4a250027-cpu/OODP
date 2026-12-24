
public class Task5 {
	public static void main(String[] args) {
		
		Dog d = new Dog();
		Cat c = new Cat();
		
		d.name = "Tommy";
        d.weight = 15.5;
        d.color = "Brown";
        d.age = 3;
        d.breed = "German Shepherd";
        d.isIndoor = true;
        
        c.name = "Kitty";
        c.weight = 4.5;
        c.color = "White";
        c.age = 2;
        c.height = 10;
        
        System.out.println("Name: " + d.name);
        System.out.println("Weight: " + d.weight);
        System.out.println("Color: " + d.color);
        System.out.println("Age: " + d.age);
        System.out.println("Breed: " + d.breed);
        System.out.println("Is Indoor: " + d.isIndoor);
        
        System.out.println("Name: " + c.name);
        System.out.println("Weight: " + c.weight);
        System.out.println("Color: " + c.color);
        System.out.println("Age: " + c.age);
        System.out.println("Height: " + c.height);
        
        
        
        
		
	}

}

class Animal{
	String name,color;
	Integer age;
	Double weight;
	
}

class Dog extends Animal{
	String breed;
	Boolean isIndoor;
	
}

class Cat extends Animal{
	Integer height;
}
