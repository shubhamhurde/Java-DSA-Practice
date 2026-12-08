//find the Peak Element in a Bitonic Array
class Demo29
{
    public  static void main(String args[])
    {
        int arr[] = {1, 3, 8, 12, 4, 2};
                    // 0  1  2  3   4  5                                
                      //       mid                         
        int low = 0; // 3
        int high = arr.length-1; // 3

        while(low < high)
        {
          int mid = low + (high - low)/2;
          if(arr[mid] > arr[mid+1])
              high = mid;
          else
              low = mid+1;
        }
        System.out.println(arr[high]);
    }
}