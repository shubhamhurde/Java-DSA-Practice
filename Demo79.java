//write a program to shift vowels at last of word in sentence each word vowels at last of that word

class Demo79
{
    public static void main(String args[])
    {
        String str = "java language python c";
        String words[] = str.split("\\s+");
        String result = "";

       for(int i=0; i<=words.length-1; i++)
       {
          String word = words[i];
          String vowels = "";
          String consonents = "";

          for(int j=0; j<=word.length()-1; j++)
          {
             char ch = word.charAt(j);
             if("aeiouAEIOU".indexOf(ch) != -1)
             {
                vowels += word.charAt(j);
             }
             else
             {
                consonents += word.charAt(j);
             }
          }
          result += consonents + vowels;

             if(i < words.length-1) 
             {
                result += " ";
             }
       }
      System.out.println(result);
    }
}