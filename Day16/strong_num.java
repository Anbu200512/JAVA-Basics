public class strong_num{
    public static void main(String args[]){
        System.out.print(strong(145));
    }
    static Boolean strong(int n){
        int sum=0;
        int x=n;
    for(;n>0;){
        int d=n%10;
        sum=sum+fact(d);
        n=n/10;
    }
    // System.out.print(sum);
    if(sum==x){
        return true;
    }
       return false;
    }
    static int fact(int n){
        int f=1;
        int i=1;
        while(i<=n){
            f=f*i;
            i++;
        }
         return f;
    }
}
