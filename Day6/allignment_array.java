public class allignment_array{
    public static void main(String args[]){
        array1();
    }
    public static void array1(){
        int[] input= {1,0,1,0,1,0,1,0,1,0,1,1,0,0,1,1,1};
        
        for (int i = 0; i < input.length; i++) {
            for(int j=i+1;j < input.length; j++){
                if(input[i]<input[j]){
                    int temp=input[i];
                    input[i]=input[j];
                    input[j]=temp;
                }   
            }
             System.out.print(input[i]+" ");
            
        }
        
        

    }
}