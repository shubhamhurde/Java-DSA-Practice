//write a program to capitalize every alternate letter of word in a string 
class Demo84
{
    public static void main(String args[])
    {
        String str = "hello i am a java developer";

        String result = "";
        String s[] = str.split("\\s+");

        for(int i = 0; i <= s.length - 1; i++)
        {
            String c = s[i];

            for(int j = 0; j <= c.length() - 1; j++)
            {
                char ch = c.charAt(j);

                if(j % 2 == 0)
                {
                    result += Character.toUpperCase(ch);
                }
                else
                {
                    result += ch;
                }
            }

            if(i < s.length - 1)
            {
                result += ' ';
            }
        }

        System.out.println(result);
    }
}