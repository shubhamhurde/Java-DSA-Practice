//Maximum Sum Subarray of Size K(Fixed Sliding Window)
    
class Demo53
{
    public static int findMaxSum(int[] arr, int k)
    {
        int sum = 0;
        int i = 0;

        // Calculate first window
        while(i < k)
        {
            sum += arr[i];
            i++;
        }

        int maxSum = sum;

        // Slide the window
        while(i < arr.length)
        {
            sum = sum - arr[i-k] + arr[i];

            maxSum = Math.max(maxSum, sum);
            i++;
        }

        return maxSum;
    }

    public static void main(String args[])
    {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        System.out.println("Maximum Sum: " + findMaxSum(arr, k));
    }
}


