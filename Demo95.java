//Find maximum element in an array
class Demo95
{
    static int max(int arr[], int n)
    {
        if(n == 1)
            return arr[0];

        return Math.max(arr[n-1], max(arr, n-1));
    }

    public static void main(String args[])
    {
        int arr[] = {10, 25, 5, 40, 15};

        System.out.println(max(arr, arr.length));
    }
}