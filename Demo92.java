//write a program sum of digit
class Demo92
{
   static int countDigit(int n)
   { 
       if(n == 0)
          return 0;

      return n%10 + countDigit(n/10);
   }
   public static void main(String args[])
   {
      System.out.print(countDigit(5124));
   }
}