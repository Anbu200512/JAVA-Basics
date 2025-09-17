public class DecimalNumberToBinary{

    public static void main(String args[]){
        System.out.print(Decimalbinary(56.9));
    }
    static int Decimalbinary(double a){
        int n=(int)a;
        int sum=0;
        int p=1;
        while(n>0){
            int d=n%2;
            sum=sum+d*p;
            p=p*10;
            n=n/2;
        }
        return sum;
    }
}