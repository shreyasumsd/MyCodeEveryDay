package IntegerArrayPQs;

public class Q11StepCounts 
{
    public static int[] countSteps(int[] arr)
    {
        int count = 0;
        int best = arr[0];

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] > 10000)
            {
                count++;
            }

            if (arr[i] > best)
            {
                best = arr[i];
            }
        }

        return new int[] {count, best};
    }

    public static void main(String[] args)
    {
        int[] arr = {8000, 12000, 10500, 9000, 15000};

        int[] result = countSteps(arr);

        System.out.println("Days above 10000: " + result[0]);
        System.out.println("Best day's steps: " + result[1]);
    }    
}
