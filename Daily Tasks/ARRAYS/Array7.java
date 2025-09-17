
import java.util.Arrays;

public class Array7{
    public static void main (String args[]){
        System.out.print(Arrays.toString(array(5)));
    }
    static int[] array(int input){
        int []a=new int[input];
        int index=0;
        for (int i = 1; i <=input*2; i++) {
            if(i%2==1){
                a[index]=i*i;
                index++;
            }
           
        }
        return a;
    }
}