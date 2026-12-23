//write a program to sort word based on the length of word
class Demo78
{
   public static void main(String args[])
   {
      String str = "java language python c";

      String words[] = str.split("\\s+");

      for(int i = 0; i < words.length-1; i++)
      {
         for(int j = 0; j < words.length-1-i; j++)
         {
            if(words[j].length() > words[j+1].length())
            {
               String temp = words[j];
               words[j] = words[j+1];
               words[j+1] = temp;
            }
         }
      }

      for(int i = 0; i < words.length; i++)
      {
         System.out.print(words[i] + " ");
      }
   }
}