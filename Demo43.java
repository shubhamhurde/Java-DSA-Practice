//Rotate an array by K steps to the right or left
import java.util.Arrays;
class Demo43
{
    public static void main(String[] args) 
    {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
         
        int n = arr.length;

       /*
        //Left Rotation by K Steps
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
        reverse(arr, 0, n-1);
       */
        
        //Right Rotation by K Steps
        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);

       System.out.println(Arrays.toString(arr));
    }
     
    static void reverse(int arr[], int start, int end)
    {
         while(start < end) 
         {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
           
            start++;
            end--;
         }      
    }
}
    