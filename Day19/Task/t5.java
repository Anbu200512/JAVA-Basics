
import java.util.Arrays;
public class t5{
    public static void main(String arg[]){
        one(5);
    }
    static void one(int n){
        int []a=new int[n];
        int ind=0;
        for(int i=1;i<=n*2;i++){
            if(i%2==0){
               a[ind]=i;
               ind++;
            }
            // System.out.print(a[i]);
        }
        System.out.print(Arrays.toString(a));
        
    }
}