public class LargestDigitInNum{
    public static void main(String[] args) {
        System.out.print(LargestDigit(7649027));
    }
    static int LargestDigit(int n){
        int a=0;
        while(n>0){
            int d=n%10;
            if(d>a){
                a=d;
            }
            n=n/10;
        }
        return a;
    }
}