public class gcd{
    public static void main(String args[]){
        System.out.print(gcdOf(12,9));
    }
    static int gcdOf(int n1,int n2){
        int sum=1;
        int min=0;
        if(n1<n2)
           min=n1;
        else
           min=n2;
        for(int i=2;i<=min;i++){
            if(n1%i==0 && n2%i==0){
                sum=sum*i;
                n1=n1/i;
                n2=n2/i;
                i--;
            } 
        }
        return sum;
    }
}