public class Fibonacci_numbers {
    public static void main(String[] args) {
        int n=5;
        int f=1;
        int k=0;
        // int a=n-1;
        // int b=n-2;
        // System.out.print(a+b);   
        if(n>1){
            for (int i = 0; i < n; i++) {
                for(int j=1;j<n;j++){
                    k=f*i;
                    f*i=n-1 + n-2;
                    System.out.print(k);
                }
                
            }
            // n=(n-1)+(n-2);
        } 
    }
}