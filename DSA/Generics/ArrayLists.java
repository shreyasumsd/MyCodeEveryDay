package DSA.Generics;

import java.util.*;

public class ArrayLists 
{
    public static void main(String[] args) 
    {
        ArrayList<String> batch2 = new ArrayList<>();
        
        batch2.add("sachin");
        batch2.add("harsha");
        batch2.add("shreyas");

        /* for(int i = 0; i< batch2.size() ; i++)
        {
            String name = batch2.get(i);
            System.out.println(name + " " + name.length());
        }
 */
        batch2.addFirst("milan");
        batch2.addLast("hemanth");

        /* for(int i = 0; i< batch2.size() ; i++)
        {
            String name = batch2.get(i);
            System.out.println(name + " " + name.length());
        } */

        batch2.removeFirst();
        batch2.removeLast();

        System.out.println();


        for(int i = 0; i< batch2.size() ; i++)
        {
            String name = batch2.get(i);
            System.out.println(name + " " + name.length());
        }

        if(batch2.contains("sachin"))
        {
            System.out.println("sachin in the list");
        }
    }    
}
