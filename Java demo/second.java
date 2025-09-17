public class second{
    public static void main(String Args[])
    {
        int input = 123456789;
        int prime=0;
        for(int i=0;i<10;i++)
        {
            int digit = input%10;
            if(digit>1){
            if(digit==2 || digit==3)
            {
              prime = prime+digit;
              System.out.print(digit);
            }
            else if(digit%2!=0 && digit%3!=0)
            {
                prime = prime+digit;
                System.out.print(digit);
            }
            }
            input = input/10;
        }
        System.out.println(prime);
}
}