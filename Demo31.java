//Remove duplicates from a sorted array(in-place)
import java.util.Arrays;
class Demo31
{
   public static void main(String[] args)
   {
       int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
  
       int j = 0;
       
  
       for(int i=0; i<=nums.length-1; i++)
       {
         if(nums[i] != nums[j])
         {
            j++;
            nums[j] = nums[i];
         }
       }
       int k = j+1;
      System.out.println("Number if unique elements: "+ k );
      System.out.println("Arrays after removing duplicate: "+Arrays.toString(Arrays.copyOf(nums, k)));
   }  
}