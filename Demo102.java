//find the sum of first and last digit of a number
class Demo102
{
   public static void main(String args[])
   {
       int n = 203051;

       int last = n%10;
       int temp = n;
       int first = 0;
       int sum = 0;
  
       while(temp > 9)
       {
          temp /= 10;
       }

       if(temp <= 9)
       {
          first = temp;;
          sum = first + last;
       }

       System.out.println(sum);
   }
}