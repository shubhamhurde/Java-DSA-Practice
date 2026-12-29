//Check if a number is a Duck number(contains 0 but does not start with 0)
class Demo114 {
    public static void main(String args[]) {
        int n = 85046; // Cannot start with 0 in Java int
        int temp = n;
        boolean flag = false;

        while (temp != 0) {
            if (temp % 10 == 0) {
                flag = true; // Found a zero!
                break;
            }
            temp /= 10;
        }

        if (flag) {
            System.out.println(n + " is a Duck Number.");
        } else {
            System.out.println(n + " is not a Duck Number.");
        }
    }
}

/*class Demo114 {
    public static void main(String args[]) {
        String num = "08546"; // Change to "85046" to test a true Duck number

        // Must NOT start with '0', AND must contain '0' somewhere after index 0
        if (num.charAt(0) != '0' && num.contains("0")) {
            System.out.println(num + " is a Duck Number.");
        } else {
            System.out.println(num + " is not a Duck Number.");
        }
    }
}
*/
