public class increment_array{
    public static void main(String[] args) {
        array1();
    }
    public static void array1(){
        int[] input = {1,3,4,5,6,7};
        int sum =0;
        for(int i=1;i<input.length;i++){
            sum=sum+i;
            
        }
        System.out.print(sum+" ");
    }
}