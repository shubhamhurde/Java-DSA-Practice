//write a program count digit in a string
class Demo81
{
   public static void main(String args[])
   {
      String str = "abc 123 java 456";

      int count = 0;
 
      for(int i=0; i<=str.length()-1; i++)
      {
        char ch = str.charAt(i);
 
         if(ch >= '0' && ch <= '9')
         {
            count++;
         }
      }
      System.out.println("Total digit: "+count);
   }
}