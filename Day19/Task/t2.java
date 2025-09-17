
import java.util.Arrays;

public class t2{
    public static void main(String arg[]){
        one(5);
    }
    static void one(int n){
        int []a=new int[n*2];
        for(int i=0;i<n*2;i++){
            a[i]=i+1;
            
        }
        System.out.print(Arrays.toString(a));
        
    }
}