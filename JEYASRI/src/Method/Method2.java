package Method;

public class Method2 {
	String name2()

	{
		String frame="d";
		String name="sri";
		return frame+name;
	}
	public static void main(String[] args) {
		Method2 j=new Method2();
		String f=j.name2();
		System.out.println("with return no parameter");
		System.out.println(f);
		System.out.println(j.name2());

	}

}
