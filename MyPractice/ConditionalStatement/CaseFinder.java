package MyPractice.ConditionalStatement;

import java.util.Scanner;

public class CaseFinder 
{
    public static void findTheCaseOfAlphabet(char character)
    {
        if(character > 65 && character < 90)
        {
            System.out.println("Uppercase Letter");
        }
        else if(character > 97 && character < 122)
        {
            System.out.println("Lowercase Letter");
        }
        else if(character > 48 && character < 57)
        {
            System.out.println("Digit");
        }
        else
        {
            System.out.println("Special Character");
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Character: ");
        char character = sc.next().charAt(0);

        findTheCaseOfAlphabet(character);

        sc.close();
    }    
}
