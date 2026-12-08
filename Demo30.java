//implement Non-Comparison Sorting algorithms(Count Sort / Radix Sort)

import java.util.Arrays;

class Demo30 {
    public static void main(String[] args) {

        int[] arr = {4, 2, 2, 8, 3, 3, 1};

        int max = arr[0];

        // Find maximum number
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Count frequency
        int[] count = new int[max + 1];

        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Sort array
        int index = 0;

        for (int i = 0; i < count.length; i++) {
            for (int j = 0; j < count[i]; j++) {
                arr[index] = i;
                index++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
