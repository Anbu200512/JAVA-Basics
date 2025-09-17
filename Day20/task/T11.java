
import java.util.Arrays;

public class T11{
    public static void main(String[] args) {
        int input=5;
        System.out.print(Arrays.toString(array(input)));
    }
    static int[] array(int input){
        int []a=new int[input];
        int index=input;
        for(int i=0;i<input;i++){
            a[i]=index;
            index--;
        }
        return a;
    }
}