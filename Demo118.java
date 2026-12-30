//find the Nth prime number
class Demo118
{
    public static void main(String args[])
    {
        int n = 7;

        int count = 0;
        int prime = 2;

        while(count < n)
        {
            boolean isPrime = true;

            for(int i = 2; i <= prime/2; i++)
            {
                if(prime % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime)
            {
                count++;
            }

            if(count < n)
            {
                prime++;
            }
        }
        System.out.println(prime + " is the " + n + "th prime number");
    }
}