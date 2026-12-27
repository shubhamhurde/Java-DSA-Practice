//Extract and print first and last digit of a number
class Demo101
{
  public static void main(String args[])
  {
     int n = 768593;
     
     int temp = n;
     int last = n%10;
     int first = 0;
      
     while(temp > 9)
     {
       temp /= 10;

       if(temp <= 9)
       first = temp;
     }
    
    System.out.println("first digit of a number "+n+" is: "+first);
    System.out.println("last digit of a number "+n+" is: "+last);
  }
}