//Four Sum Problem (4Sum): Find all unique Quadruplets that sum up to targeted value
 
import java.util.*;
class Demo48
{
   public static List<List<Integer>> fourSum(int[] nums)
   {
         List<List<Integer>> result = new ArrayList<>();
         for(int i=0; i<nums.length; i++)
         {
            for(int j=i+1; j<nums.length; j++)
            {
                 for(int k=j+1; k<nums.length; k++)
                 {
                    for(int l=k+1; l<nums.length; l++)
                    {
                        int sum = nums[i] + nums[j] + nums[k] + nums[l];
      
                       if(sum == 0)
                       {
                          List<Integer> quadruplets = Arrays.asList(
                           nums[i], nums[j], nums[k], nums[l]
                       );
                    
                            result.add(quadruplets);      
                    }

                    }
                 }
            }
         }
         return result;
   }
   public static void main(String[] args)
   {
      int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
      
        List<List<Integer>> result = fourSum(nums);

        System.out.println(result);
   }
}