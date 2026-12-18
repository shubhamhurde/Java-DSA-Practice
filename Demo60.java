//Find the Intersection of Two Arrays(Common element)

import java.util.Arrays;

class Demo60
{
    public static void main(String args[])
    {
        int arr1[] = {1, 2, 2, 3, 4};
        int arr2[] = {2, 2, 4, 5};

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        int i = 0;
        int j = 0;

        while(i < arr1.length && j < arr2.length)
        {
            if(arr1[i] == arr2[j])
            {
                System.out.print(arr1[i]+" ");
                i++;
                j++;
            }
            else if(arr1[i] < arr2[j])
            {
                i++;
            }
            else
            {
                j++;
            }
        }
    }
}
