package Method;

public class Method3 {
	public String meth(String fname,String name)
	{
		return fname+name;
	}
	public static void main(String[] args) {
	Method3 g=new Method3();
	String result =g.meth("sarma","dinesh" );
	System.out.println(result);
	Method3 g1=new Method3();
	System.out.println(g1.meth("fairy", "sri"));
	
	
			

	}

}
