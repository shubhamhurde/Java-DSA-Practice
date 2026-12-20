//Maximum product subarray(handling positive and negative values)

class Demo63 {
    public static void main(String args[]) {

        int[] arr = {3, -1, 4};

        int currentMax = arr[0];
        int currentMin = arr[0];
        int maxProduct = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int temp = currentMax;

            currentMax = Math.max(arr[i], Math.max(currentMax * arr[i], currentMin * arr[i]));

            currentMin = Math.min(arr[i], Math.min(temp * arr[i], currentMin * arr[i]));

            maxProduct = Math.max(maxProduct, currentMax);
        }

        System.out.println(maxProduct);
    }
}
