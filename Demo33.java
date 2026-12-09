//Remove dublicate from unsorted array(Using HashSet Extra Space)
import java.util.*;

class Demo33 {
    public static void main(String[] args) {

        int[] arr = {4, 2, 7, 2, 4, 9, 1, 7, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int[] result = new int[set.size()];

        int j = 0;

        for (int num : set) {
            result[j] = num;
            j++;
        }

        System.out.println("Original Array: " + Arrays.toString(arr));

        System.out.println("After Removing Duplicates: "
                + Arrays.toString(result));
    }
}