//Find  a pair with a given difference in a sorted array

import java.util.Arrays;
class Demo49
{
    public static int[] twoSub(int[] nums, int target)
    {
       int low = 0;
       int high = 1;
   
       while(high < nums.length)
       {
          int diff = nums[high] - nums[low];
         
          if(diff == target)
          {
             return new int[]{nums[low], nums[high]};
          }
          else if(diff < target)
          {
             high++;
          }
          else
          {
              low++;
          }
        
          if(low == high)
          {
             high++;
          }
       }
        return new int[]{};
    }
   
    public static void main(String[] args)
    {
       int[] nums = {1, 3, 5, 8, 10};
       int target = 4;   
    
       int[] result = twoSub(nums, target);
       System.out.println(Arrays.toString(result));
    }
}

/*
class Demo49
{
   public static void main(String args[])
   {
       int[] nums = {1, 3, 5, 8, 10};
       int target = 4;
      
       for(int i=0; i<nums.length; i++)
       { 
          for(int j=i+1; j<nums.length; j++)
          {
             int diff = nums[j] - nums[i];
   
             if(diff == target)
             {
                  System.out.println("["+nums[i]+", "+nums[j]+"]");
                  break;
             }
          }
       }
   }
}
*/