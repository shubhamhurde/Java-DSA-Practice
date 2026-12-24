//write a program to sum the digit from String
class Demo82
{
   public static void main(String args[])
   {
     String str = "abc 123 java 456";
 
     int sum = 0;
 
     for(int i=0; i<=str.length()-1; i++)
     {
         char ch = str.charAt(i);
 
         if(ch >= '0' && ch <= '9') 
         {
            sum += ch - '0';
         }
     }
     System.out.println(sum);
   }
}