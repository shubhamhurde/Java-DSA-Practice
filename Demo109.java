//Remove all odd digits from a number and form a new number with the remaining even digit
class Demo109
{
   public static void main(String args[])
   {
      int n = 123456;
 
      int rev = 0;
 
      while(n != 0)
      {
         int digit = n%10;
        
         if(digit % 2 == 0)
         {
           rev *= 10;
           rev += digit;
         }
         n /= 10;
      }
 
      int result = 0;
      
      while(rev != 0)
      {
         int digit = rev%10;
 
         result *= 10;
         result += digit;
         rev /= 10;
      }
      System.out.println(result);;
   }
}