package IntegerArrayPQs;

public class Q18SignChanges 
{
    public static int findSignChanges(int arr[])
    {
        int count = 0;
        
        for(int i =0; i< arr.length; i++)
        {
            if(arr[i] < 0)
            {
                count ++;
            }
        }
        return count;
    }
    
    public static void main(String[] args) 
    {
        int arr[] = {3, -2, -5, 4, 6, -1};

        int result = findSignChanges(arr);
        System.out.println("The sign changes: " + result + " times");
    }    
}
