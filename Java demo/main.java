public class main{
    public static void main(String []args)
    {
        int input = 123456;
        int reverse  = 0;
        for(int i=0;i<6;i++){
            int digit=input%10;
            reverse=(reverse*10)+digit;
           input = input/10;
        }
        System.out.println(reverse); 
    }
}