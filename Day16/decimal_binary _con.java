public class decimal_binary_con{
    public static void main(String args[]){
        System.out.print(DtoB(50));
    }
    static int DtoB(int x){
        int sum=0;
        int p=1;
        while(x>0){
            int d=x%2;
            x=x/2;
            sum=sum+d*p;
            p=p*10;
        }
        return sum;
    }
}