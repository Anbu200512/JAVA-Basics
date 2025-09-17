
import java.util.Arrays;

public class plusOne{
    public static void main(String args[]){
        int []n={1,3,5,7,8,4,5};
            for (int i = 0; i < n.length; i++) {
                if(i==n.length-1){
                     n[n.length-1]=n[n.length-1]+1;
                }
                //  System.out.print(n[i]);
            }
            System.out.print(Arrays.toString(n));
    }
}