package IntegerArrayPQs;

public class Q13IncreasingOrder 
{
    public static boolean checkIncreasingOrder(int[] array)
    {
        if(array == null)
        {
            return false;
        }
        if(array.length == 0)
        {
            return false;
        }

        for(int i = 0; i< array.length - 1; i++)
        {
            if(array[i] > array[i + 1])
            {
                return false;
            }
        }
        return true;

    }
    
    public static void main(String[] args) 
    {
        int[] array = {2, 5, 9, 14};
        boolean result = checkIncreasingOrder(array);
        System.out.println(result);
    }    
}
