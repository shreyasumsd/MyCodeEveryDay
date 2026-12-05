package IntegerArrayPQs;

public class Q15ShoppingCart 
{
    public static int giveDiscounts(int[] array)
    {
        if(array == null || array.length == 0)
        {
            System.out.println("Array is Empty");
            return 0;
        }

        int sum = 0;
        int totalAmountToPay = 0;

        for(int i = 0; i < array.length; i++)
        {
            sum = sum + array[i];
            int discount = (sum*10)/100;
            if(sum > 1000)
            {
                totalAmountToPay = sum - discount;
            }
        }

        {
            System.out.println("Total Cart Price: " + sum);
        }

        return totalAmountToPay;
    }
    
    public static void main(String[] args) 
    {
        int[] array = {400, 350, 450};
        int result = giveDiscounts(array);
        System.out.println("Total price after discount: " + result);
    }
}