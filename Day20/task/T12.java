
import java.util.Arrays;

public class T12{
    public static void main(String[] args) {
        int input=5;
        System.out.print(Arrays.toString(array(input)));
    }
    static int[] array(int input){
        int []a=new int[input*2];
        int index=input*2;
        for(int i=0;i<input*2;i++){
            a[i]=index;
            index--;
        }
        return a;
    }
}