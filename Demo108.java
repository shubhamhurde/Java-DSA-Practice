//Replace all occurance of digit 0 with digit 5 in an integer
class Demo108
{
    public static void main(String args[])
    {
        int n = 10203;
        int rev = 0;

        while(n != 0)
        {
           int digit = n%10; 
           rev *= 10;

           if(digit == 0)
               rev += 5;
           else
               rev += digit;
 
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
       System.out.println(result);
    }
}