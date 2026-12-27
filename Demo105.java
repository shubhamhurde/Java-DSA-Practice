//find the smallestest digit in a given number
class Demo105
{
   public static void main(String args[])
   {
     int n = 258397;
    
     int smallest = n%10;
     
     while(n != 0)
     {
       int small = n%10;
       
       if(small < smallest)
          smallest = small;

       n/=10;
     }
     if(n==0)
       System.out.println("Smallet number is: "+smallest);
   }
}