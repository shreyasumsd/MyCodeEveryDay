package IntegerArrayPQs;

public class Q19HighestRunsScoredInAOver
{
    public static int getHighestRunsScoredOverIndex(int arr[])
    {
        int index = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > arr[index])
            {
                index = i;
            }
        }
        return index + 1;
    }

    public static void main(String[] args)
    {
        int arr[] = {6, 12, 4, 15, 9};

        int result = getHighestRunsScoredOverIndex(arr);
        System.out.println(result);
    }
}
