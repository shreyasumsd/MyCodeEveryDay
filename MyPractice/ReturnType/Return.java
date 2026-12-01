package MyPractice.ReturnType;

public class Return 
{
    public static int getNumber()
    {
        return 100;
    }

    public static int add(int a, int b)
    {
        int sum = a + b;
        return sum;
    }

    public static int findMax(int[] arr)
    {
        int largest = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                largest = arr[i];
            }
        }

        return largest;
    }
    
    public static void main(String[] args) 
    {
        int result = getNumber();
        System.out.println(result);

        int result2 = add(4, 5);
        System.out.println(result2);

        int[] arr = {90, 25, 5, 80, 40};
        int result3 = findMax(arr);
        System.out.println(result3);
    }    
}
