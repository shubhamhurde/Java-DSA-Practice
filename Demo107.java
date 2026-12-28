//Check if the digits of a number are in strictly decreasing order(e.g., 7531)
class Demo107
{
   public static void main(String args[])
   {
        int n = 7531;
        int prev = 0;
        Boolean flag = true;
 
        while(n > 0)
        {
           int digit = n%10;
           
           if(digit < prev)
           {
             flag = false;
             break;
           }
          prev = digit;
          n /= 10;
        }

        if(flag)
            System.out.println("Strictly Decreasing");
        else
            System.out.println("Not Decreasing");
   }
}