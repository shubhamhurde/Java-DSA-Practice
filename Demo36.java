//Find the Missing Number in an array containing numbers from 1 to N.

import java.util.Arrays;
class Demo36
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 4, 5};
       
        int j = 1;
        for(int i=0; i<arr.length; i++)
        { 
           if(arr[i] != j)
           {
              break;
           }
           j++;
        }
       System.out.println("Find missing number in array: "+Arrays.toString(arr));
       System.out.println("Missing number is: "+ j);

       int[] nums = new int[arr.length+1]; 
       int k = 0;
       while(k < nums.length)
       {
          if (k < j - 1) {
             nums[k] = arr[k];
          }
          else if (k == j - 1) {
             nums[k] = j;
          }
          else {
             nums[k] = arr[k - 1];
          }
          k++;
       }
       System.out.println("Complete Array: "+Arrays.toString(nums));
    }      
}