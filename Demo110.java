//swap the first and last digit of a given numbers
class Demo110
{
    public static void main(String args[])
    {
        int n = 12345;
        int temp = n;

        int last = n % 10;
        int first = n;

        int div = 1;

        while(first >= 10)
        {
            first = first / 10;
            div = div * 10;
        }

        int middle = (temp % div) / 10;

        int result = last * div + middle * 10 + first;

        System.out.println(result);
    }
}