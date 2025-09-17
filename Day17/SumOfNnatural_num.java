public class SumOfNnatural_num{
    public static void main(String[] args) {
        System.out.print(Natural_num(5));    
        }
        static int Natural_num(int n){
            int sum=0;
            for(int i=0;i<=n;i++){
                sum=sum+i;
            }
            return sum;
        }
}