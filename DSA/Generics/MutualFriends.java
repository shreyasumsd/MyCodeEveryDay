package DSA.Generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;


public class MutualFriends 
{
    public static ArrayList<String> getMutualFriends(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> mutualFriends = new ArrayList<>();
        for (int i = 0; i < list1.size(); i++)
        {
            String name1 = list1.get(i);

            for (int j = 0; j < list1.size(); j++)
            {
                String name2 = list2.get(j);
                if(name1.equalsIgnoreCase(name2))
                { 
                    mutualFriends.add(name1);
                }
            }
        }
        return mutualFriends;
    }

    public static ArrayList<String> getMutualFriendsV2(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> mutualFriends = new ArrayList<>();

        for (String name1 : list1)
        {
            for (String name2 : list2)
            {
                if (name1.equalsIgnoreCase(name2))
                {
                    mutualFriends.add(name1);
                }
            }
        }

        return mutualFriends;
    }

    public static ArrayList<String> getMutualFriendsFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> mutualFriends = new ArrayList<>();
        HashSet<String> list1Set = new HashSet<String>();
        for (String name1 : list1)
        {
            list1Set.add(name1.toLowerCase());
        }

        for (String name2 : list2)
        {
            if(list1Set.contains(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }

        return mutualFriends;
    }

    //hashMap
    public static ArrayList<String> getMutualFriendsVeryFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> mutualFriends = new ArrayList<>();
        HashMap<String, Integer> list1Map = new HashMap<String, Integer>();
        for (String name1 : list1)
        {
            list1Map.put(name1.toLowerCase(), 1);
        }

        for (String name2 : list2)
        {
            if (list1Map.containsKey(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }

        return mutualFriends;
    }
    
    public static void main(String[] args) 
    {
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();   
        
        list1.add("Milan");
        list1.add("PrajwalKashyapa23");
        list1.add("Pavan");
        list1.add("RadPradyu");
        list1.add("Vaibhav");

        System.out.println("List 1:" + list1);
        System.out.println();

        list2.add("Milan");
        list2.add("PrajwalKashyapa23");
        list2.add("Pavan");
        list2.add("theBereft");
        list2.add("InduFitness");

        System.out.println("List 2:" + list2);

        System.out.println();

        ArrayList<String> mutualFriends = getMutualFriends(list1, list2);
        System.out.println("Mutual Friends: " + mutualFriends);

        System.out.println();

        ArrayList<String> mutualFriendsV2 = getMutualFriendsV2(list1, list2);
        System.out.println("Mutual Friends V2 list: " + mutualFriendsV2);

        System.out.println();

        ArrayList<String> mutualFriendsFast = getMutualFriendsFast(list1, list2);
        System.out.println("Mutual Friends Fast list: " + mutualFriendsFast);

        System.out.println();
        
        ArrayList<String> mutualFriendsVeryFast = getMutualFriendsVeryFast(list1, list2);
        System.out.println("Mutual Friends Very Fast list: " + mutualFriendsVeryFast);
    }    
}
