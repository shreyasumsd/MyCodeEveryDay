package DSA.Recursion;

public class Print0ToN 
{
    public static void printNumbers(int n) 
    {
        if (n < 0) 
        {
            return;
        }

        printNumbers(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) 
    {
        printNumbers(5);
    }
}