package polymorphism;
class meow{
	String name="meow";
	public void sound() {
		System.out.println("meow is sound");
	}
}
class Dog extends meow{
	String name="dog";
	public void sound() {
		super.sound();
		System.out.println("dog barks");
	}
	void printInfo() {
		System.out.println("parent name:"+super.name);
		super.sound();
		System.out.println("child name:"+name);
		sound();
		
	}
}
public class Methodoveriding {

	public static void main(String[] args) {
		Dog dog=new Dog();
		dog.sound();
		dog.printInfo();
		
	}

}
