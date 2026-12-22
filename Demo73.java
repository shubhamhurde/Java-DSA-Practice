//write a program to replace voweles at last of string
class Demo73
{
   public static void main(String args[])
   {
      String str = "hello";
      String result = "";
      String vowels = "";

      for(int i=0; i<str.length(); i++)
      {
        char ch = str.charAt(i);
         
        if("aeiouAEIOU".indexOf(ch) != -1)
        {
          vowels += ch;
        }
        else
        {
          result += ch;

        }
      }
      result = result + vowels;
      System.out.println(result);
   }
}