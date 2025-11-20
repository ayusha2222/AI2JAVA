import java.util.Scanner;

/*
 * Create a Calculator class and take input using Scanner class.
  * Take two number as inputs.
  * Store them in appropriate datatypes.
  * Show them using proper labels.
 */
public class Calculator
{
    public static void main(String[]arg)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the firstNumber");
     int firstNumber=sc.nextInt();
     System.out.println("Enter the secondNumber");
     int secondNumber=sc.nextInt();
     int sum=firstNumber+secondNumber;
     System.out.println("The sum is:"+sum);
     int difference=firstNumber-secondNumber;
     System.out.println("The difference is:"+difference);
     int multiplication=firstNumber*secondNumber;
     System.out.println("The multiplication is:"+multiplication);
     int division=firstNumber/secondNumber;
     System.out.println("The division is:"+division);
    
     
     
     
    }
}