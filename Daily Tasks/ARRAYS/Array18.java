
import java.util.Arrays;

public class Array18{
    public static void main (String args[]){
        System.out.print(Arrays.toString(array(5)));
    }
    static int[] array(int input){
        int []a=new int[input];
        int index=0;
        for (int i = input*2; i >0; i--) {
            if(i%2==0){
                a[index]=i*i;
                index++;
            }
           
        }
        return a;
    }
}