
import java.util.Arrays;
public class t1{
    public static void main(String arg[]){
        one(5);
    }
    static void one(int n){
        int []a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=i+1;
        }
        System.out.print(Arrays.toString(a));
    }
}