package Inheritance;
class Cat{
	void eat() {
		System.out.println("cat is eating");
	}
}
class Dog0 extends Cat{
	void bark() {
		System.out.println("dog is barking");
		
	}
}
class cat_1 extends Cat{
	void meow() {
		System.out.println("cat is meowing");
	}
}

public class Hierarchical {

	public static void main(String[] args) {
		cat_1  c=new cat_1();
		c.eat();
		c.meow();
		
		c.meow();
		

	}

}
