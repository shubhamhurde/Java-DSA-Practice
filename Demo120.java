//Find the GCD/HCF of two numbers using Euclid's substraction method

class Demo120 {
    public static void main(String[] args) {

        int a = 48;
        int b = 18;

        while (a != b) {

            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }

        System.out.println("GCD = " + a);
    }
}
//