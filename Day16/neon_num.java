public class neon_num{
    public static void main(String args[]){
        neon(9);
    }
    static void neon(int n){
        int sqr=n*n;
        int sum=0;
        while(sqr>0){
            int d=sqr%10;
            sum=sum+d;
            sqr=sqr/10;
        }
        if(sum==n){
            System.out.print("Neon number");
        }
        else{
            System.out.print("Not a Neon number");
        }
    }
}