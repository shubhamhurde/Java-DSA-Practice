//Check if a number is a spy number (sum of digit equal the product of digit )
class DMeo113
{
   public static void main(String args[])
   {
     int n = 1124;
     
     int temp = n; 
     int sum = 0;
     int product = 1;
 
     while(temp != 0)
     {
       int digit = temp%10;
       sum += digit;
       product *= digit;

       temp /= 10;
     }

        if (sum == product) {
            System.out.println(n + " is a Spy Number.");
        } else {
            System.out.println(n + " is NOT a Spy Number.");
        }
   }
}