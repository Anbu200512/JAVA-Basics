
import java.util.Arrays;

public class Array11{
    public static void main (String args[]){
        System.out.print(Arrays.toString(array(5)));
    }
    static int[] array(int input){
        int []a=new int[input];
        int index=0;
        for (int i = input; i>0; i--) {
            a[index]=i;
            index++;
        }
        // for (int i = input-1; i>=0; i--) {
            
        // }
        return a;
    }
}