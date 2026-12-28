//Check if the digits of a number are in strictly increasing order(e.g., 1357)
class Demo106
{
   public static void main(String args[])
   {
        int n = 1957;
        int prev = 10;
        Boolean flag = true;
 
        while(n > 0)
        {
           int digit = n%10;
           
           if(digit > prev)
           {
             flag = false;
             break;
           }
          prev = digit;
          n /= 10;
        }

        if(flag)
            System.out.println("Strictly Increasing");
        else
            System.out.println("Not Increasing");
   }
}