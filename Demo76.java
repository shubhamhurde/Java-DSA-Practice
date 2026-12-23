//write a program to revers individual word in string
class Demo76
{
   public static void main(String args[])
   {
      String str = "Hello World Java Programming";
      String result = "";
      
      String[] words = str.split(" ");
     
      for(int i=0; i<words.length; i++)
      {
         String word = words[i];
        
         for(int j=word.length()-1; j>=0; j--)
         {
           result += word.charAt(j);
         }
         result += " ";
      }
      System.out.println(result);
   }
}