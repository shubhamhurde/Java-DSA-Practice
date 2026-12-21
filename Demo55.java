//Count Subarrays with k different integer
class Demo55
{
    public static int subarraysWithKDistinct(int[] nums, int k)
    {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public static int atMost(int[] nums, int k)
    {
        int start = 0;
        int count = 0;

        int[] freq = new int[20001];

        for(int end = 0; end < nums.length; end++)
        {
            if(freq[nums[end]] == 0)
            {
                k--;
            }

            freq[nums[end]]++;

            while(k < 0)
            {
                freq[nums[start]]--;

                if(freq[nums[start]] == 0)
                {
                    k++;
                }

                start++;
            }

            count += end - start + 1;
        }

        return count;
    }

    public static void main(String args[])
    {
        int[] nums = {1, 2, 1, 2, 3};
        int k = 2;

        int result = subarraysWithKDistinct(nums, k);

        System.out.println("Count of subarrays: " + result);
    }
}         