public class alternateDigitSum{
    public static void main(String[] args) {
        System.out.print(alternatedigit(112));
    }
    static int alternatedigit(int n){
        int digit= countdigit(n);
        int sum=0;
           while(n>0){
            int d=n%10;
            n=n/10;
            if(digit%2==0){
                sum=sum-d;
            }
            else{
                sum=sum+d;
            }
            digit--;
        } 
        return sum;
    }
    static int countdigit(int n){
        int c=0;
        while(n>0){
            n=n/10;
            c++;
        }
        return c;
    }


}