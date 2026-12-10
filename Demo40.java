//Group Negative numbers to one side and positive numbers to the others

import java.util.Arrays;

class Demo40
{
    public static void main(String[] args)
    {
        int[] arr = {1, -2, 3, -4, 5, -6};
                                                //[-2 ,-4, -6, 1, 5, 3]
                                                //             l                    
                                                //                   h                    
        int low = 0;
        int high = 0;

        while(high < arr.length)
        {
           if(arr[high] < 0)
           {
             int temp = arr[low];
             arr[low] = arr[high];
             arr[high] = temp;             

             low++;
           }
           high++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
