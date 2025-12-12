package Inheritance;
interface J1{
	void showA();
	}
interface D1 {
	void showB();
	}
class S implements J1,D1{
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
class D extends S{
	void showD()
{
		System.out.println("this is form d");}
}

public class Hybrid {

	public static void main(String[] args) {
		D obj=new D();
		
		obj.showA();
		obj.showB();
		obj.showC();
		obj.showD();
		
		
	}

}
