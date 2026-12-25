//write a program to count soecial character in string
class Demo85
{
    public static void main(String args[])
    {
        String str = "hello@123#java$developer!";

        int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(!Character.isLetterOrDigit(ch) && ch != ' ')
            {
                count++;
            }
        }

        System.out.println("Special characters count: " + count);
    }
}