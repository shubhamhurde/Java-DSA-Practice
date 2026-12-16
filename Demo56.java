//Longest Substring / Subarray without Repeating Character

import java.util.*;

public class Demo56
{
   public static int lengthOfLongestSubstring(String s){
      Set<Character> window = new HashSet<>();
      int left = 0;
      int maxLength = 0;
      
      for(int right = 0; right < s.length(); right++)
      { 
         char currentChar = s.charAt(right);

         while(window.contains(currentChar))
         {
             window.remove(s.charAt(left));
                left++;
         }
            window.add(currentChar);
            maxLength = Math.max(maxLength, right - left + 1);
      }
        return maxLength;
   }
   public static void main(String args[])
   {
       String input = "abcabcbb";
       System.out.println("Max Length: " + lengthOfLongestSubstring(input));
   }
}

