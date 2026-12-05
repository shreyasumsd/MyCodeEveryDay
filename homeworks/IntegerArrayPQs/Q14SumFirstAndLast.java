package IntegerArrayPQs;

public class Q14SumFirstAndLast 
{
    public static int findSumOfFirstAndLastElement(int[] array)
    {
        if(array == null)
        {
            System.out.println("Array is Null");
            return 0;
        }
        if(array.length == 0)
        {
            System.out.println("Array is Empty");
            return 0;
        }

        int sum = 0; 

        for(int i = 0; i< array.length - 1; i++)
        {
            sum = array[0] + array[array.length - 1];
        }
        return sum;
    }
    
    public static void main(String[] args) 
    {
        int[] array = {7, 3, 9, 4};
        int result = findSumOfFirstAndLastElement(array);
        System.out.println(result);
    }
}
