//Move  all zeros to the end of the array while maintaining order
import java.util.*;

class Demo39
{
    public static void main(String[] args)
    {
        int[] arr = {0, 1, 0, 3, 12};

        int low = 0;
        int high = 0;

        while(high < arr.length)
        {
            if(arr[high] != 0)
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


/*
import java.util.*;
class Demo39
{
   public static void main(String[] args)
   {
       int[] arr = {0, 1, 0, 3, 12};
        
       int low = 0;
       int high = low + 1;
       
       while(high < arr.length)
       {
           if(arr[low] == 0 && arr[high] == 0)
           {
              high++;
           }
           else{
              int temp = arr[low];
              arr[low] = arr[high];
              arr[high] = temp;
              
              low++;
              high++;
           }
       }
      System.out.println(Arrays.toString(arr));
   }
}*/