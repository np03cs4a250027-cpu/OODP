
public class Task4 {

	public static void main(String[] args) {
		Child c = new Child();
		c.displayChild();
		c.displayParent();
		c.displayGrant();

	}

}

class Grandparent{
	void displayGrant() {
		System.out.println("I am Grandparent");
	}
}

class Parent extends Grandparent{
	void displayParent() {
		System.out.println("I am Parent");
	}
}

class Child extends Parent{
	void displayChild() {
		System.out.println("I am a Child");
	}
	
}


