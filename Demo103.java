//count how many even and odd numbers are present inn our digit
class Demo103
{
   public static void main(String args[])
   {
      int n = 123456789;
      
      int even = 0;
      int odd = 0;
 
      while(n != 0)
      {
         int digit = n % 10;

         if(digit % 2 != 0)
            odd++;
         else
            even++;
        
          n /= 10;
      }
      if(n == 0)
      System.out.println("Count of even number is: "+even+" and odd is: "+odd );
   }
}