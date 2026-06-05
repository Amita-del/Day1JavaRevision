import java.util.Scanner;
public class InputAndOutput
{ 
	  public static void main(String[] args)
	  {
		int num1,num2,sum;
		//Input
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter first number:");
		num1=sc.nextInt();
		System.out.print("Enter second number:");
		num2=sc.nextInt();
		//Processing
		sum=num1+num2;
		//Output
		System.out.println("Output="+sum);
	  }
}
