public class array2{
    public static void main(String[] args) {
        array();
    }
    public static void array(){
        int[] input={1,0,2,0,3,0,4,0,5,0,6,0,7,0};
        
        for (int i = 0; i < input.length; i++) {
            int[] output1 =new int[input.length];
            int[] output2 =new int[input.length];

            for (int j =i+1 ; j < input.length; j++) {
                if(input[i]==0){
                    output1[i];
                }
                else{
                    output2[i];
                } 
            }
            System.out.print(output1[i]+ output2[i]);
            
        }
    }
}