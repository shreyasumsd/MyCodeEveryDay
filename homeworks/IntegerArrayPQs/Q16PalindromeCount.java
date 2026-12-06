package IntegerArrayPQs;

public class Q16PalindromeCount 
{
    public static int countPalindromes(int[] array)
    {
        if(array == null || array.length == 0)
        {
            return 0;
        }

        int count = 0;

        for(int i = 0; i < array.length; i++)
        {
            int num = array[i];
            int original = num;
            int reverse = 0;

            while(num > 0)
            {
                int remainder = num % 10;

                reverse = (reverse * 10) + remainder;

                num = num / 10;
            }

            if(original == reverse)
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args)
    {
        int[] array = {121, 45, 7, 1331, 80};

        int result = countPalindromes(array);
        System.out.println(result);
    }
}