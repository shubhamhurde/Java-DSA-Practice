//write a program to sort words in sentence on the basis of first alphabet of every words in sentence
class Demo77
{
   public static void main(String[] args)
   {
      String str = "java python c language";

      String[] words = str.split("\\s+");

      for(int i = 0; i < words.length-1; i++)
      {
         for(int j = 0; j < words.length-1-i; j++)
         {
            if(words[j].compareToIgnoreCase(words[j+1]) > 0)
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