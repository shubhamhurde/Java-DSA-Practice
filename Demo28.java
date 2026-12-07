//Find the Minimum element in a Rotated Sorted Array using binary search
class Demo28
{
   public static void main(String[] args)
   {
        int[] nums = {4, 5, 6, 7, 9, 1, 2};
         
        int low = 0;
        int high = nums.length-1;

        while(low < high)
        {
           int mid = low + (high - low)/2;
           if(nums[mid] > nums[high])
           {
                low = mid+1;
           }
           else
           {
              high = mid;
           }
        }
      System.out.println("Minimum element is: " + nums[low]);
   }
}