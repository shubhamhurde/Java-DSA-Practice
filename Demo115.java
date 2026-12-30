//check if a number is a Buzz Number (ends with 7 or divisible by 7)
class Demo115
{
  public static void main(String[] args)
  {
        int n = 124567;
       
        int last = n%10;
        boolean flag = false;
        
        if(last == 7 || n%7 == 0)
        {
           flag = true;
        }

        if(flag)
           System.out.println(n+" is a Buzz Number");
        else
          System.out.println(n+" is not a Buzz Number");
        
  }
}