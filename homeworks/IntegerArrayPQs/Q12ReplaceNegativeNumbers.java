package IntegerArrayPQs;

public class Q12ReplaceNegativeNumbers 
{
    public static int[] replaceNegativeNumbers(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                arr[i] = 0;
            }
        }
        return arr;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {5, -3, 8, -1, 0};
        int[] result = replaceNegativeNumbers(arr);

        for (int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }    
}
