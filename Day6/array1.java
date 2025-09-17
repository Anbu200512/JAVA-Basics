public class array1{
    public static void main(String[] args) {
        array();
    }
    public static void array(){
        int[] input = {10,22,36,40,50,60};
        for (int i = 0; i < input.length; i++) {
            System.out.print(input[i]/10+" ");
        }
        for (int i = 0; i < input.length; i++) {
            System.out.print(input[i]%10+" ");
        }
    }
}