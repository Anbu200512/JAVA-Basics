public class Array51{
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
        int output[] = new int[a.length];
        for (int i = 0; i < a.length ; i++) {
            if(isPrime(a[i])){
                output[left++] = a[i];
            }
            else{
                output[right--] = a[i];
            }
        }
        return output;
    }

    static void display(int output[]){
        for (int i = 0; i < output.length ; i++) {
            System.out.print(output[i] + " ");
        }
    }


}