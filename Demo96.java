//reverse an integer using while loop(handling negative numbers)
class Demo96
{
  public static void main(String[] args)
  {
      int n = -123;
 
      int rev = 0;
      int temp = n;
   
      while(temp != 0)
      {
         rev *= 10;
         rev += temp%10;
         temp = temp/10;
      }
     System.out.println(rev);
  }
}