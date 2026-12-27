//check given number is palindrom or not
class Demo97
{
   public static void main(String args[])
   {
       int n = 12321;
    
       int temp = n;
       int rev = 0;

       while(temp != 0)
       {
          rev *= 10;
          rev += temp % 10;
          temp /= 10;
       }
    
      if(n == rev)
        System.out.println("number is palindrom");
      else
        System.out.println("number id not palindrom");
   }
}