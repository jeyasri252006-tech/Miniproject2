package Lambda;
interface contract1{
	void sim(int a,int b);
	public static void rule0() {
		System.out.println("rule0");
		
	}
	public default void rule1() {
		System.out.println();
		
	}
}

public class Withargumentlambda {

	public static void main(String[] args) {
		contract1 C1=(a,b)->{
			System.out.println("functional interface"+(a+b));
			
		};
		C1.sim(10,20);
		contract1.rule0 ();
		C1.rule1();
		
	}

}