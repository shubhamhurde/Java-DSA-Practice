//find the largest digit in a given number
class Demo104
{
   public static void main(String args[])
   {
     int n = 158397;
    
     int largest = 0;
     
     while(n != 0)
     {
       int large = n%10;
       
       if(large > largest)
          largest = large;

       n/=10;
     }
     if(n==0)
       System.out.println("Larget number is: "+largest);
   }
}