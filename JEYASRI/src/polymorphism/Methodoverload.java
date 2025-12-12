package polymorphism;
class poly{
	void display() {
		System.out.println();
	}
	void Display(int a) {
		System.out.println(a);
		
	}
	void display(int a,int b) {
		if(a<b) {
			System.out.println(a);
		}
		else {
			System.out.println(b);
		
		}
		
	}
}

public class Methodoverload {

	public static void main(String[] args) {
		System.out.println("Method overload");
		poly obj=new poly();
		obj .display();
		obj.display(5,0);
		obj.display(22,8);
		
		
	}

}
