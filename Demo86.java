//write a program to Print numbers from 1 to 10
class Demo86
{
   static void print(int n)
   {
     if(n > 10)
       return;
 
     System.out.println(n);
     print(n+1);
   }

   public static void main(String args[])
   {
     print(1);
   }
}