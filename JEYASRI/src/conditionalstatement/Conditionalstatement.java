package conditionalstatement;
import java.util.Scanner;

public class Conditionalstatement{
	public static void main(String[] args) {
	
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the number");
		int x=scan.nextInt();
		if(x==10)
		{
			System.out.println(x+"can proceed");
		}
		else
		{
			System.out.println(x+"can't proceed sorry");
		}
	}
	

}
