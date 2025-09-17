public class perfect_num{
    public static void main(String args[]){
        System.out.print(perfectnum(496));
    }
    static int perfectnum(int n){
        int sum=0;
        for(int i=0;i<=n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        return sum;
    }
}