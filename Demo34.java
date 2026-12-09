//Single Number: Find the non-repeating element where every other element appears twice (Using X-OR)
class Demo34
{
    public static void main(String[] args)
    {
        int[] arr = {4, 1, 2, 1, 2};

        int result = 0;
        
        for(int i=0; i<arr.length; i++)
        {
            result = result ^ arr[i];
        }
        System.out.println("Single Number: " + result);
    }
}