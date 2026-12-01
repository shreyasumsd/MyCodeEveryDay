
package MyPractice.Loops;

public class PrintN
{
    public static void print1ToN()
    {
        for(int num = 1; num <= 5; num++)
        {
            System.out.print(num);
        }
        System.out.println();
    }

    public static void printNTo1()
    {
        for(int num = 5; num >= 1; num--)
        {
            System.out.print(num);
        }
        System.out.println();
    }

    public static int add()
    {
        int a = 10;
        int b = 20;

        return a + b;
    }

    public static void main(String[] args)
    {
        print1ToN();
        printNTo1();

        System.out.println(add());
    }
}
