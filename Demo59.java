//Squares of Sorted Array(Sort the squares of a sorted array containing negative numbers)
import java.util.Arrays;
class Demo59
{     
    public static void main(String args[])
    {
        int arr[] = {-4, -1, 0, 3, 10};
       
        int nums[] = new int[arr.length];        
        
        int left = 0;
        int right = arr.length-1;      
 	
        int index = arr.length-1;
  
        while(left < right)
        {
            int leftSquare = arr[left] * arr[left];
            int rightSquare = arr[right] * arr[right];

            if(leftSquare > rightSquare)
            {
               nums[index] = leftSquare;
               left++;
            }
            else{
              nums[index] = rightSquare;
               right--;
            }
          index--;
        }
       System.out.println(Arrays.toString(nums));
    }
}