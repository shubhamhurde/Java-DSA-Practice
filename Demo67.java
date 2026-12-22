//Write a program to represent character of string forward and backword manner
class Demo67
{
   public static void main(String args[])
   {
     String str = "SHUBHAM";

     System.out.println("Forward Direction: ");
     for(int i=0; i<str.length(); i++)
     {
       System.out.println(str.charAt(i));
     }
     
     System.out.println("Backward Direction");
     for(int i=str.length()-1; i>=0; i--)
     {
       System.out.println(str.charAt(i));
     }
   }
}
