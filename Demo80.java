//write a program to shift all vowels of all words at the end, and new result String put according to old String spaces
//eg. hello i am java developer
//    hllmj v dv lpre oiaaaeeoe


class Demo80
{
   public static void main(String args[])
   {
      String str = "hello i am java developer";

      String s = "";
      String vowel = "";
      String word = "";

      for(int i = 0; i <=str.length()-1; i++)
      {
          char ch = str.charAt(i);

            if("aeiouAEIOU".indexOf(ch) != -1)
            {  
               if(ch != ' ')
               vowel += ch;
            }
            else
            {  
               if(ch != ' ')
               word += ch;
            }
      }

      s += word + vowel;

      String result = "";
      int j = 0;

      for(int i=0; i<=str.length()-1; i++)
      {
          char ch = str.charAt(i);
          
          if(ch != ' ')
          {
            result += s.charAt(j);
              j++;
          }
          else
          { 
            result += ' ';
          }
      }

      System.out.println(result);
   }
}
