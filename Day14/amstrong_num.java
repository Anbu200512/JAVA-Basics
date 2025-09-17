public class amstrong_num{
    public static void main(String[] args) {
        amst(153);
    }
    static void amst(int x){
        int n=x;
        int sum=0;
        while(n>0){
            int digit=n%10;
            int b=digit*digit*digit;
            sum=sum+b;
            n=n/10;
        }
        if(x==sum){
            System.out.print("true");
        }
        else{
            System.out.print("false");
        }
    }
}