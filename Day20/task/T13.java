
import java.util.Arrays;
public class T13{
    public static void main(String arg[]){
        one(5);
    }
    static void one(int n){
        int []a=new int[n];
        int ind=n;
        for(int i=0;i<n*2;i++){
            if(i%2==1){
               a[ind]=i;
               ind--;
            }
            // System.out.print(a[i]);
        }
        System.out.print(Arrays.toString(a));
        
    }
}