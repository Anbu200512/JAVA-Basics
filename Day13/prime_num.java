public class prime_num{
    public static void main(String args[]){
        prime(10);
    }
    static boolean prime(int n){
         int count=0;
         for(int i=1;i<=n;i++){
             if(n%i==0){ 
                count++;
        }
         }
        //  System.out.print(count);
         if(count==2){
            return true;
         }
         else{
            return false;
         }
    }
    
   
}