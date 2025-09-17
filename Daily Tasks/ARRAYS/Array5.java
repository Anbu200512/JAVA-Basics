
import java.util.Arrays;

public class Array5{
    public static void main (String args[]){
        System.out.print(Arrays.toString(array(5)));
    }
    static int[] array(int input){
        int []a=new int[input];
        int index=0;
        for (int i = 1; i <=input; i++) {
            a[index]=i*i;
            index++;
        }
        return a;
    }
}