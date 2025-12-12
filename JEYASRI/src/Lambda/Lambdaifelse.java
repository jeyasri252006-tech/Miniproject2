package Lambda;
interface Condition1 {
	void ifel(int a, int b);
	public static void add()
	{
		int a=10;
		int b=20;
		System.out.println("addition value is :"+(a+b));
		
	}
	public static void sunb() {
		int a=10;
		int b=20;
		if(a>b) {
			System.out.println("a is big");
		}
		else {
			System.out.println("b is big");
		}
	}
}
public class Lambdaifelse {

	public static void main(String[] args) {
	Condition1 cos=(a,b)->{
	if(a==b) {
		System.out.println("same number");
		
		}
	else {
		System.out.println("different number");
	}
		
	};
	cos.ifel(10,20);
	Condition1.add();
	Condition1.sunb();
	

	}

}
