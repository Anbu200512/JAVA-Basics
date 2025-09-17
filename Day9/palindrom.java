public class palindrom{
    public static void main(String args[]){
        int n=121;
        int b=0;
        int c=n;
            while(n>0){
            int a=n%10;
             b=(b*10)+a;
              n=n/10;
        }
         if(b==c){
            System.out.print("true");
         }
         else{
            System.out.print("false");
         }
    }
}