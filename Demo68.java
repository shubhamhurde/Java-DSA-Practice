//Write a program to shift 1st character to last from String
class Demo68
{
    public static void main(String args[])
    {
        String str = "Hello";
        
        if(str != null && str.length() > 1) 
        {
          str = str.substring(1) + str.charAt(0);
        }
        System.out.println(str);
    }
}