//check if a given number is a prime number
class Demo116
{
   public static void main(String args[])
   {
      int n = 7;
      Boolean prime = true;
    
      for(int i=3; i <= n/2; i++)
      {
         if(n % i == 0)
         {
            prime = false;
         }
      }
      if(prime)
      {
        System.out.println(n+" number is a prime");
      }
      else
      {
         System.out.println(n+" number is not a prime");
      }
   }
}