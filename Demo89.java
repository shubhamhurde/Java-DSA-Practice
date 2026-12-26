//write a program factorial of a number
class Demo89
{
   static int factorial(int n)
   {
     if(n == 0)
       return 1;
 
     return n * factorial(n-1); 
   }
   public static void main(String args[])
   {
     System.out.println(factorial(5));
   }
}