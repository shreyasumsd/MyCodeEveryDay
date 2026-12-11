package IntegerArrayPQs;

public class Q21FindBiggerArray
{
    public static int[] compareArray(int arr1[], int arr2[])
    {
        int result[] = new int[arr1.length];

        for(int i = 0; i < arr1.length; i++)
        {
            if(arr1[i] > arr2[i])
            {
                result[i] = arr1[i];
            }
            else
            {
                result[i] = arr2[i];
            }
        }

        return result;
    }
    
    public static void main(String[] args)
    {
        int[] arr1 = {4, 9, 2, 7};
        int[] arr2 = {6, 3, 8, 7};

        int[] result = compareArray(arr1, arr2);

        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
}