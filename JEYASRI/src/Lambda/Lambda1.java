package Lambda;
interface Greeting{
	void sayhello();
	default void display() {
		System.out.println("hello");
	}
}

public class Lambda1 {

	public static void main(String[] args) {
		Greeting greet=()->
				{
					System.out.println("hello is id lambda");
				};
				greet.sayhello();
				greet.sayhello();
				greet.sayhello();
				

	}

}
