package operator;

public class operator {
	public static void main(String[] args) {
		int a=10,b=5;
		
		
		//arithmetic operator
		System.out.println("Arithmetic operator");
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a*b="+(a*b));
		
		
		//Relational operators
		System.out.println("\nRealtional operators");
		System.out.println("a==b:"+(a==b));
		System.out.println("a!=b:"+(a!=b));
		System.out.println("a>b:"+(a>b));
		System.out.println("a<b:"+(a<b));
		System.out.println("a>=b:"+(a>=b));
		System.out.println("a<=b:"+(a<=b));
		
		
		//logical operators
		boolean x=true,y=false;
		System.out.println("\nlogical operators");
		System.out.println("x&&y:"+(x&&y));
		System.out.println("x||y:"+(x||y));
		System.out.println("!x:"+(!x));
		
		
		//Bitwise operators
		System.out.println("\nBitwise operators");
		System.out.println("a&b="+(a&b));
		System.out.println("a|b="+(a|b));
		System.out.println("a^b="+(a^b));
		System.out.println("~a="+(~a));
		System.out.println("a<<2="+(a<<2));
		System.out.println("a>>2="+(a>>2));
		
		//Assignmnt operators
		int c=10;
		System.out.println("\nAssignmnt operators");
		c+=5;System.out.println("c+=5->"+c);
		c-=3;System.out.println("c-=3->"+c);
		c*=2;System.out.println("c*=2->"+c);
		c/=4;System.out.println("c/=4->"+c);
		c%=3;System.out.println("c%=3->"+c);
		
		//unary operators
		System.out.println("\nunary operators");
		int d=10;
		int e=5;
		System.out.println("+a="+d);
		System.out.println("-b="+e);
		System.out.println("++a="+(++d));
		System.out.println("--b="+(--e));
		System.out.println("--b="+(e--));
		
		
		//Ternary operators
		System.out.println("\nTernary operators");
		String result =(a>b)?"a is greater than":"b is greater";
		System.out.println("Result:"+result);
	

		
		
		
		    
		

	}

}
