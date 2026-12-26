//write a program to revers the number
class Demo93
{
   static int revers(int n, int rev)
   {
      if(n == 0)
         return rev;

      return revers(n/10, rev*10 + n%10);
   }
   public static void main(String args[])
   {
      System.out.println(revers(123, 0));
   }
}

