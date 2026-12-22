//write a program to replace at vowels of string with ascending number like
class Demo74
{
   public static void main(String args[])
   {
      String str = "hello";
      String result = "";
      int count = 1;
     
      for(int i=0; i<str.length(); i++)
      {
         char ch = str.charAt(i);
         
         if("aeiouAEIOU".indexOf(ch) != -1)
         {
           result += count;
           count++;
         }
         else
         {
           result += ch;
         }
      }
        System.out.println(result);
   }
}