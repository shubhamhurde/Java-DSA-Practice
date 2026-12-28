//swap the first and last digit of a given numbers
class Demo110
{
    public static void main(String args[])
    {
        int n = 12345;
        int temp = n;

        int last = n % 10;

        int count = 1;

        while(temp > 9)
        {
            temp /= 10;
            count *= 10;
        }

        int first = n;
        first /= count;

        int middle = n % count;
        middle /= 10;

        int result = last * count;
        result += middle * 10;
        result += first;

        System.out.println(result);
    }
}