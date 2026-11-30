package MyPractice.ConditionalStatement;

import java.util.Scanner;

public class ElectricBillCalculator 
{
    public static void calculateElectricBill(int units)
    {
        int bill = 0;
        
        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        } else {
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }

        System.out.println("Electricity Bill = Rs." + bill);
        
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Electricity units: ");
        int units = sc.nextInt();

        calculateElectricBill(units);
        
        sc.close();
    }    
}
