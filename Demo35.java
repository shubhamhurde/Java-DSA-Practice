//find two non-repeating elements in an array where all other elements appear twice.
class Demo35
{
    public static void main(String[] args)
    {
        
        int[] arr = {1, 2, 1, 3, 2, 5};
 
        int xor = 0;       
        // step1: XOR all elements
        for(int i=0; i<arr.length; i++)
        {
           xor = xor ^ arr[i];
        }
 
        // step2: find rightmost element
        int rightmostBit = xor & (-xor);
        
        int num1 = 0;
        int num2 = 0;

        // step3 : devide into two groups
        for(int i=0; i<arr.length; i++)
        {
           if((arr[i] & rightmostBit) != 0)
           {
               num1 = num1 ^ arr[i];
           }
           else
           {
               num2 = num2 ^ arr[i];
           }
        }
        
        System.out.println("Non-repeating elements: "
                + num1 + " and " + num2);
    }
}