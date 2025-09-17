public class palindrome{
    public static void main(String args[]){
        palin(12201);
    }
    static void palin(int n){
        int ans=0;
        int c=n;
        while(c>0) {
            int a=c%10;
            ans=(ans*10)+a;
            c=c/10;
        }
        // System.out.print(b);
        if(ans==n){
            System.out.print(" palindrome");
        }
        else{
            System.out.print(" not a palindrome");
        }
    }
}