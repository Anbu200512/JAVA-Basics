
import java.util.Arrays;
public class Array53{
    public static void main(String args[]){
        int input1[]={1,2,3,4,5,6};
        int input2[]={6,7,8,9};
        System.out.print(Arrays.toString(array(input1, input2)));
    }

    static int[] array(int []input1 ,int []input2 ){
        int output[] = new int[input2.length];
        int index = 0;
        for(int i=0; i<input1.length-1; i++){
            if(input1[i]%2==0){
                output[index] = input1[i];
                index++;
            }
        }
         for(int i=0; i<input2.length-1; i++){
            if(input2[i]%2==0){
                output[index] = input2[i];
                index++;
            }
        }
        return output;
    }
       
}
        