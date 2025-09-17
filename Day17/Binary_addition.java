public class Binary_addition{
    public static void main(String[] args) {
        int a=1110;
        int b=0011;
        System.out.println(BinaryAdition1(a,b));
        // System.out.println(BinaryAdition2(b));
    }
    static int BinaryAdition1(int a,int b){
        int sum1=0;
        int p1=1;
        while(a>0){
            int d1=a%2;
            sum1=sum1+d1*p1;
            p1=p1*10;
            a=a/2;
        }
        int sum2=0;
        int p2=1;
        while(b>0){
            int d2=b%2;
            sum2=sum2+d2*p2;
            p2=p2*10;
            b=b/2;
        }
        int c=sum1+sum2;
        return c;
    }
    }
