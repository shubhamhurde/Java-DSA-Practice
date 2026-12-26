//write a program to Count digits of a number
class Demo91
{
   static int countDigit(int n)
   { 
       if(n == 0)
          return 0;

      return 1 + countDigit(n/10);
   }
   public static void main(String args[])
   {
      System.out.print(countDigit(5124));
   }
}
                    