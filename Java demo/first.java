public class first{
    public static void main(String args[])
    {
        int input = 123456789;
        int sum = 0;
         for(int i=0;i<9;i++)
         {
            int digit = input%10;
                 sum = sum + digit;
            input = input/10;
         }
         System.out.println(sum);
    }
    
}