import java.util.Scanner;
public class SwapTwoNumber
{
	  static void swap()
	  {
		int num1,num2;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter first number:");
		num1=sc.nextInt();
		System.out.print("Enter second number:");
		num2=sc.nextInt();
		System.out.println("Numbers before swapping");
		System.out.println("NUM1="+num1);
		System.out.println("NUM2="+num2);

		//Statements to swap both number
		int temp;
		temp=num1;
		num1=num2;
		num2=temp;

		System.out.println("Numbers after swapping");
		System.out.println("NUM1="+num1);
		System.out.println("NUM2="+num2);
	  }
	  public static void main(String[] args)
	  {
		SwapTwoNumber.swap();	
	  }
}
