package IntegerArrayPQs;

public class Q20CompareMarks 
{
    public static int compareRaviAndSitaMarks(int[] raviMarks, int[] sitaMarks)
    {
        int count = 0;

        for(int i = 0; i< raviMarks.length; i++)
        {
            if(raviMarks[i] > sitaMarks[i])
            {
                count++;
            }
            
        }
        return count;
    }

    public static void main(String[] args)
    {
        int [] raviMarks = {78, 65, 90, 55, 82};
        int [] sitaMarks = {70, 80, 85, 60, 82};

        int result = compareRaviAndSitaMarks(raviMarks, sitaMarks);
        System.out.println(result);
    }    
}
