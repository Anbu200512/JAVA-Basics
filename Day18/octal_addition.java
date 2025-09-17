public class  octal_addition{
    public static void main(String args[]){
        System.out.print(octaladd(777,777));
    }
    static int octaladd(int n1,int n2){
        int carry=0;
        int pow=1;
        int r=0;
        int sum=0;
        while(n1>0 || n2>0){
            int d1=n1%10;
            int d2=n2%10;
            if(n1!=0 && n2!=0){
                 r=(d1+d2+carry)%8;
                carry=(d1+d2+carry)/8;
                sum=sum+r*pow;
            }
            else if(n1==0){
                 r=(d2+carry)%8;
                carry=(d2+carry)/8;
                sum=sum+r*pow;
            }
            else if(n2==0){
                 r=(d1+carry)%8;
                 carry=(d1+carry)/8;
                sum=sum+r*pow;
            }
            pow=pow*10;
            n1=n1/10;
            n2=n2/10;
        }
        if(carry >0)
        sum=sum+carry*pow;
        return sum;
    }
}