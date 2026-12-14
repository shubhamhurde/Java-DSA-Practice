//find SubArray with Given Sum(Sliding window approach for positive integer)
import java.util.*;
class Demo52
{
   public static int[] findSubArray(int[] arr, int targetSum)
   {
      int low = 0;
      int high = 0;
      int sum = 0;

      while(high < arr.length)
      {
        sum += arr[high];
 
         while(sum > targetSum && low < high )
         {
           sum = sum - arr[low];
           low++;
         }

         if(targetSum == sum)
         {
           return new int[]{low, high};
         }
         
        high++;
      } 
      return new int[]{};
   }   

   public static void main(String[] args)
   {
        int[] arr = {15, 2, 4, 8, 9, 5, 10, 23};
        int targetSum = 23;
 
        int[] result = findSubArray(arr, targetSum);
      
        if(result.length > 0)
        {
           System.out.println("Start index: "+ result[0]);
           System.out.println("End index :"+ result[1]);

           System.out.println("SubArray: "+
                 Arrays.toString(Arrays.copyOfRange(arr, result[0], result[1]+1)));
        }
        else
        {
           System.out.println("SubArray not found");
        }
   }
}