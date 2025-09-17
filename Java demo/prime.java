public class prime{
    public static void main(String[] args) {
        {
            int input = 123456;
            int prime = 0;
            int pow = 1;
            for(int i=0;i<6;i++)
            {
              int  digit = input%10;
                if(digit>1)
                {
                    if(digit==2 || digit==3)
                    {
                        prime = prime+digit*pow;
                        pow=pow*10;
                    }
                    else if(digit%2!=0 && digit%3!=0)
                    {
                        prime = prime+digit*pow;
                        pow=pow*10;
                    }
                }
                input = input/10;
            }
            System.out.println(prime);
        }
    }
}