package MyPractice.ConditionalStatement;

import java.util.Scanner;

public class GreaterNumber 
{
    public static void findGreater(int num1, int num2)
    {
        if(num1 == num2)
        {
            System.out.println("Both numbers are equal");
        }
        else if(num1 > num2)
        {
            System.out.println(num1 + " is Greater");
        }
        else
        {
            System.out.println(num1 + " is Smaller");
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1: ");
        int num1 = sc.nextInt();
        System.out.println("Enter number 2: ");
        int num2 = sc.nextInt();

        findGreater(num1, num2);
        sc.close();
    }
}
