//write a programs to count words from string
class Demo75
{
   public static void main(String[] args)
   {
      String str = "Hello World Java Programming";
   
      String[] words = str.split(" ");
       System.out.println("Total words: " + words.length);
   }
}