//Check if a number contains any repeating digit
import java.util.HashSet;
class Demo112
{
   public static void main(String args[])
   {
     int n = 12325;

     HashSet<Integer> seen = new HashSet<>();
     Boolean repeat = false;
 
     while(n!=0)
     {
       if(!seen.add(n%10))
       {
          repeat = true;
          break;
       }
       n/=10;
     }
     System.out.println((repeat)? "Repeating digits found" : "All digits unique");
   }
}