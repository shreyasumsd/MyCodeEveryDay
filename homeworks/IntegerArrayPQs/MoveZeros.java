package IntegerArrayPQs;

public class MoveZeros 
{
    public static int[] moveZeros(int[] arr) 
    {
        if(arr == null)
        {
            System.out.println("Array is null");
            return null;
        }

        int index = 0;

        for (int i = 0; i < arr.length; i++) 
        {
            if (arr[i] != 0) 
            {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < arr.length) 
        {
            arr[index] = 0;
            index++;
        }

        return arr;
    }

    public static void main(String[] args) 
    {

        // int[] arr = {0, 0, 0, 0, 1, 2, 3, 4};
        int[] arr = null;
        int[] result = moveZeros(arr);

        for (int i = 0; i < result.length; i++) 
        {
            System.out.print(result[i] + " ");
        }
    }
}