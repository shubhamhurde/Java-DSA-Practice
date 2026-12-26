//write a program to Print numbers from 1 to 10
class Demo87
{
   static void print(int n)
   {
     if(n < 1)
       return;
 
     System.out.println(n);
     print(n-1);
   }

   public static void main(String args[])
   {
     print(10);
   }
}