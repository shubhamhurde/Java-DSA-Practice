//find the duplicate number in an array of size N+1 (Floyd's Tortoise Hare Cycle Detection)
class Demo37
{
    public static void main(String[] args)
    {
        int[] arr = {1, 3, 4, 2, 2};
        
        int slow = arr[0];
        int fast = arr[0];
 
        //detect sycle
        do{
           slow = arr[slow];
           fast = arr[arr[fast]];
        }while(slow != fast);
 
       //slow reset 
       slow = arr[0];
     
       // detects dplicate
       while(slow != fast)
       {
         slow = arr[slow];
         fast = arr[fast];
       }
      System.out.println("Duplicate: "+slow);
     System.out.println("Fast: " + fast);
    }
}
