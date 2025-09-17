public class arrayAddition{
    public static void main(String args[]){
         int []ar={1,2,3,4,5,6,7,8,9};
         array(ar);
    }
    static void array(int ar[]){
        int sum=0;
        for(int i=0;i<ar.length;i++){
            sum=sum+ar[i];
        }
        System.out.print(sum);
    }
}