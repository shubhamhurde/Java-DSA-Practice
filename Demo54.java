//Smallest Subarray with a Sum Greater than k( Variablesliding window)
class Demo54
{
    public static int smallestSubarray(int[] arr, int k)
    {
         int start= 0;
         int end = 0;
       
         int sum = 0;
         int minLength = Integer.MAX_VALUE;
         
         while(end < arr.length)
         {
            sum += arr[end];
            
            while(sum > k)
            { 
               int length = end - start+1;
           
               minLength = Math.min(minLength, length); 

               sum = sum - arr[start];
                  start++;
            }
            end++;
         }
         return minLength;
    }

    public static void main(String args[])
    {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;
 
        int result = smallestSubarray(arr, k);
        System.out.println(result);
    }
}
