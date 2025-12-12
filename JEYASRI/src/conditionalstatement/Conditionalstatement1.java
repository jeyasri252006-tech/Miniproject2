package conditionalstatement;

public class Conditionalstatement1 {
	public static void main(String[]args) {
		int n=0;
		if(n>=1)
		{
			if(n>5)
			{
				System.out.println("average");
				}
			else if(n>=5 && n<9) {
				System.out.println("good");
			}
			else if(n==10)
			{
				System.out.println("excellent");
			}
			else {
				System.out.println("enter valid number");
			}
			}
		else {
			System.out.println("number should not by zero");
		}
	}

}
