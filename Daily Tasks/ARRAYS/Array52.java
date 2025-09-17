public class Array52{
    public static void main (String args[]){
        int input[] = {1,2,3,4,5,6,7,8,9};
        int r[] = findPrime(input);
        display(r);
    }

    static boolean isPrime(int n){
        int count = 0;
        for (int i = 1; i <= n ; i++) {
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            return true;
        }
        else{
            return false;
        }
    }

    static int[] findPrime(int []a){
        int left = 0;
        int right = a.length - 1;
        int output[] = new int[9];
        int primeSum = 0;
        int nonprimeSum = 0;
        for (int i = 0; i < a.length ; i++) {
            if(isPrime(a[i])){
                if(a[i]!=0){
                     primeSum = primeSum + a[i];
                output[left] = primeSum;
                }
               
            }
            else{
                 if(a[i]!=0){
                nonprimeSum = nonprimeSum + a[i];
                output[right] = nonprimeSum;
                 }
            }
        }
        
        
        return output;
    }

    static void display(int output[]){
        int b[] = new int[9];
        for (int i = 0; i < output.length ; i++) {
            if(output[i]!=0){
                b[i]=output[i];
               System.out.print(output[i] + " ");
            }
            
        }
    }
}