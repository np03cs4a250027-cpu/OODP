
public class Task7 {
	public static void main(String[] args) {
		Catss c = new Catss("Kitty", 4.5, "Persian");

        
        System.out.println("Name: " + c.name);
        System.out.println("Weight: " + c.weight);
        System.out.println("Breed: " + c.breed);

        
        c.makeSound();
		
	}

}

class Anima{
	String name;
	Double weight;
	
	Anima(String name,Double weight){
		this.name=name;
		this.weight=weight;
	}
	
	void makeSound() {
		System.out.println("Makes sound");
	}
}

class Catss extends Anima{
	String breed;
	
	Catss(String name, Double weight, String breed){
		super(name,weight);
		this.breed=breed;
		
	}
	
	@Override
    void makeSound() {
        super.makeSound();
        System.out.println("Cat says Meow ");
    }
}
	
