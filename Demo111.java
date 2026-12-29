//Calculate the average of all digits in a number
class Demo111
{
   public static void main(String args[])
   {
      int n = 123;

      int sum = 0;
      int count = 0;

      while(n != 0)
      {
         sum += n%10;
         n /= 10;
         count++;
      }
      double avg = (double)sum / count;
      System.out.println(avg);
   }
}