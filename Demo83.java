//write a program to capitalize every word first letter in sentence 
class Demo83
{
    public static void main(String args[])
    {
       String str = "hello i am a java developer";
       
       String result = "";
       String  s[] = str.split("\\s+");
       
       String firstPart = "";
       String secondPart = "";
       for(int i=0; i<=s.length-1; i++)     
       {
          String ch = s[i];
          
          firstPart = ch.substring(0, 1);   
          String c = firstPart.toUpperCase();

          secondPart = ch.substring(1);
         
          result += c + secondPart;
          if(i < s.length-1)  
          {
            result += ' ';
          }
       } 
       System.out.println(result);
    }
}