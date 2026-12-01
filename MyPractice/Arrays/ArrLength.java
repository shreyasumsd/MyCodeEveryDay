package MyPractice.Arrays;

public class ArrLength 
{
    public static void findArrayLength(int [] arr)
    {
        if (arr == null) 
        {
            System.out.println("Array is null");
        }

        if (arr.length == 0) 
        {
            System.out.println("Array is empty");
        }

        int count = 0;
        for(int i = 0; i<arr.length; i++)
        {
            count++;
            System.out.print(arr[i] + ", ");
        }
        System.out.println();
        System.out.println("Count: " + count);
    }

    public static void printFirstMiddleAndLastElement(int[] arr)
    {
        if(arr == null)
        {
            System.out.println("Array is Null");
        }
        if(arr.length == 0)
        {
            System.out.println("Array is empty");
        }

        int n = arr.length;

        System.out.println("First: " + arr[0]);
        System.out.println("Middle: " + arr[n / 2]);
        System.out.println("Last: " + arr[n - 1]);
    }

    public static void calculateSum(int[] arr)
    {
        int sum = arr.length;
        float average = 0;
        for(int i = 0; i< arr.length; i++)
        {
            sum = sum + arr[i];
            average = sum/arr.length;
        }
        System.out.println(sum);
        System.out.println(average);
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {4, 8, 1, 9, 2, 9, 8, 8};

        findArrayLength(arr);
        printFirstMiddleAndLastElement(arr);
        calculateSum(arr);
    }    
}