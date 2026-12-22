//Write a program to sort each character of string
class Demo71
{
   public static void main(String args[])
   {
      String str = "java";

      if(str != null && str.length() > 1)
      { 
        char[] chars = str.toCharArray();
      
         for(int i=0; i<chars.length-1; i++)
         {
            for(int j=0; j<chars.length-1-i; j++)
            {
               if(chars[j] > chars[j+1])
               {
                 char temp = chars[j];
                 chars[j] = chars[j+1];
                 chars[j+1] = temp;
               }
            }
         }
         str = new String(chars);
      } 
       System.out.println(str);
   }
}


/*
import java.util.Arrays;

public class Demo71{
    public static void main(String[] args) {
        String str = "java";

        if (str != null && str.length() > 1) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            str = new String(chars);
        }

        System.out.println(str); // Output: aajv
    }
}

*/