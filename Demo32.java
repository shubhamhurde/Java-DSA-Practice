//Remove dublicate from unsorted array(Using HashSet)
import java.util.*;
class Demo32
{
    public static void main(String[] args)
    {
        int[] arr = {4, 2, 7, 2, 4, 9, 1, 7, 5};
        
        HashSet<Integer> set = new HashSet<>();
   
        for(int i=0; i<arr.length; i++)
        {
           set.add(arr[i]);
        }

        System.out.println("Array after removing duplicates: "+ set);
    }
}
