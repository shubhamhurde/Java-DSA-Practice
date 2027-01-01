//Calculate the sum of all Prime numbers in a given range [A, B]
class Demo119
{
    public static void main(String args[])
    {
        int a = 1;
        int b = 10;

        int sum = 0;

        for(int i = a; i <= b; i++)
        {
            boolean isPrime = true;

            if(i < 2)
            {
                isPrime = false;
            }

            for(int j = 2; j <= i/2; j++)
            {
                if(i % j == 0)
                {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime)
            {
                sum += i;
            }
        }

        System.out.println("Sum = " + sum);
    }
}	//