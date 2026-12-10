package DSA.Generics;

import java.util.HashSet;

public class ThreeSum
{
    public static boolean threeSum(int[] arr)
    {
        for (int i = 0; i < arr.length - 2; i++)
        {
            HashSet<Integer> set = new HashSet<>();

            for (int j = i + 1; j < arr.length; j++)
            {
                int complement = -(arr[i] + arr[j]);

                if (set.contains(complement))
                {
                    return true;
                }

                set.add(arr[j]);
            }
        }

        return false;
    }

    public static void main(String[] args)
    {
        int[] arr = {-1, 0, 1, 2, -1, -4};

        System.out.println(threeSum(arr));
    }
}