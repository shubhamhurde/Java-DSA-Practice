//Merge two sorted arrays into a single sorted array
import java.util.Arrays;
class Demo44
{
    public static void main(String[] args) 
    { 
       int[] arr1 = {1, 3, 5, 7};
       int[] arr2 = {2, 4, 6, 8};
 
       int n = arr1.length;
       int m = arr2.length;
 
       int[] result = new int[n+m];

       int i=0, j=0, k=0;
  
       while(i < n && j < m)
       {
           if(arr1[i] < arr2[j])
           {
               result[k] = arr1[i];
               k++;
               i++;       
           }
           else
           {
               result[k] = arr2[j];
               k++;
               j++;	
           }
       }
       
       while(i < n)
       {
           result[k] = arr1[i];
           k++;
           i++;
       }

       while(j < n)
       {
           result[k] = arr2[j];
           k++;
           j++;
       }

       System.out.println(Arrays.toString(result));
    }
}