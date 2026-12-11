//Merge two sorted arrays without extra space(in-place merege)

import java.util.Arrays;

class Demo45 {
    public static void main(String[] args) {

        int[] arr1 = {1, 4, 7, 8, 10}; //i=2
        int[] arr2 = {2, 3, 9};        //j=0

        for (int i = 0; i < arr1.length; i++) {

               if(arr1[i] > arr2[0])
               {
                  int temp = arr1[i];
                  arr1[i] = arr2[0];
                  arr2[0] = temp;
  
                  Arrays.sort(arr2);
               }
        }

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
    }
}

