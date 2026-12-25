//write a program to shift last character to first
class Demo69
{
   public static void main(String args[])
   {
      String str = "Hello";
      
      if(str != null && str.length()	 > 1)
      {
         char lastChar = str.charAt(str.length()-1);
         String restOfString = str.substring(0, str.length()-1);
         str = lastChar + restOfString;
      }
      System.out.println(str);
   }
}