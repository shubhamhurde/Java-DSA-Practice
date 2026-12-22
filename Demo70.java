//write a program to swap first and last character from string
class Demo70
{
   public static void main(String args[])
   {
      String str = "Hello";
       
      if(str != null && str.length() > 1)
      {
        char first = str.charAt(0);
        char last = str.charAt(str.length()-1);
        String middle = str.substring(1, str.length()-1);
  
        str = last + middle + first;
        System.out.println(str);
      }
   }
} 