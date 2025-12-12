package Inheritance;
interface A{
	void showA();
	}
interface B {
	void showB();
	}
class C implements A,B{
	public void showA() {
		System.out.println("this is form A");
		
	}
	public void showB() {
		System.out.println("this is form B ");
	}
	public void showC() {
		System.out.println("this is form C");
	}
	
	
}
public class Multipleinheritance {

	public static void main(String[] args) {
		C obj=new C();
		obj.showA();
		obj.showB();
		

	}

}
