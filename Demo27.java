//find the Ceil and Floor of a given target elements in a sorted array

class Demo27
{
    public static void main(String args[])
    {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int target = 5;

        int low = 0;
        int high = arr.length - 1;

        int floor = -1;
        int ceil = -1;

        while(low <= high)
        {
            if(arr[low] <= target)
            {
                floor = arr[low];
                low++;
            }
            else
            {
                break;
            }
        }

        while(high >= 0)
        {
            if(arr[high] >= target)
            {
                ceil = arr[high];
                high--;
            }
            else
            {
                break;
            }
        }

        System.out.println("Floor is: " + floor);
        System.out.println("Ceil is: " + ceil);
    }
}
