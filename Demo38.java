//Find both the missing number and duplicate number in single array, int[] arr = {1, 2, 2, 4, 5};


class Demo38
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 2, 4, 5};

        int duplicate = -1;
        int missing = -1;

        for(int i = 1; i <= arr.length; i++) //i = 2
        {
            int count = 0;

            for(int j = 0; j < arr.length; j++)  
            {
                if(arr[j] == i)
                {
                    count++;
                }
            }

            if(count == 2)
            {
                duplicate = i;
            }
            else if(count == 0)
            {
                missing = i;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
