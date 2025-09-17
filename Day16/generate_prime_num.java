public class generate_prime_num{
    public static void main(String []args){
        generatePrime(100);
    }
    static Boolean checkPrime(int n){
        int c=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
            }
        }
        if(c==2){
            return true;
        }
        else{
            return false;
        }
    }
    static void generatePrime(int n){
        for(int i=1;i<=n;i++){
            if(checkPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
}