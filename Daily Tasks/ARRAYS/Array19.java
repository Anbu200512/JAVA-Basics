
// import java.util.Arrays;

public class Array9{
    public static void main (String args[]){
        int input =5;
        int out[]=primeNum(input);
        display(out);
    }

    
    static boolean checkPrime(int n){
        int c=0;
        for(int i=1 ; i<=n;i++){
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


    static void display(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println(" ");
    }


    static int[] primeNum(int n){
        int a[]=new int[n];
        int x=2;
        for(int i=n-1;i>=0;i--){
            x = tofindPrime(x);
            a[i]=x;
            x++;
        }
        return a;
    }


    static int tofindPrime(int n){
        while(true){
            if(checkPrime(n)){
                return n;
            }
            else{
                n++;
            }
        }
    }


}