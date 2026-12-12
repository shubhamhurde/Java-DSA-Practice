//Two sum problem:Check if there exist two numbers in the array whose sum equals the Target
import java.util.Arrays;
class Demo46
{
   public static int[] twoSum(int[] nums, int target)
   {
    
     for(int i=0; i<nums.length; i++)
     {
        for(int j=i+1; j<nums.length; j++)
        {
           int sum = nums[i] + nums[j];
           if(sum == target)
           {
              System.out.println("["+i+", "+j+"]");
              return new int[]{i, j};
           }  
        }
     }
      return new int[]{};
   }
      
   public static void main(String[] args)
   {
     int[] nums = new int[]{2, 7, 11, 15};
     int target = 9;
  
      int[] result = twoSum(nums, target);
       System.out.println(Arrays.toString(result)); 
   }
}
   