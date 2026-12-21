//Check if there exists a Subarray with 0 sum
import java.util.*;
class Demo64
{
   public static void main(String args[])
   {
        int[] arr = {4, 2, -3, 1, 6};
        
        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;
 
        for(int num : arr)
        {
          sum += num;

          if(sum == 0 || set.contains(sum))
          {
            found = true;
            break;
          }
          set.add(sum);     
       }
       System.out.println(found);
   }
}