package DSA.Generics;

import java.util.HashMap;

public class Anagram 
{
    public static boolean isAnagram(String str1, String str2)
    {
        if (str1.length() != str2.length())
        {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str1.length(); i++)
        {
            char ch = str1.charAt(i);

            if (map.containsKey(ch))
            {
                map.put(ch, map.get(ch) + 1);
            }
            else
            {
                map.put(ch, 1);
            }
        }

        for (int i = 0; i < str2.length(); i++)
        {
            char ch = str2.charAt(i);
            
            if (!map.containsKey(ch))
            {
                return false;
            }

            map.put(ch, map.get(ch) - 1);

            if (map.get(ch) < 0)
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args)
    {
        String str1 = "listen";
        String str2 = "silent";

        System.out.println(isAnagram(str1, str2));
    }
}