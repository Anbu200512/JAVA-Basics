
import java.util.Arrays;

public class Array16{
    public static void main (String args[]){
        System.out.print(Arrays.toString(array(5)));
    }
    static int[] array(int input){
        int []a=new int[input*2];
        int index=0;
        for (int i = input*2; i >0; i--) {
            a[index]=i*i;
            index++;
        }
        return a;
    }
}