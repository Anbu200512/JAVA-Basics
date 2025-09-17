
import java.util.Arrays;

public class pascal2{
    public static void main(String args[]){
      array(5);
    }

    static void array(int n){
        int a[][]=new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                if(j==0 || j==i){
                    a[i][j]=1;
                }
                else{
                     a[i][j]= a[i-1][j-1]+ a[i-1][j];
                }
            }  
        }
        display(a,n);
    }


    static int[][] display(int [][]a, int n){
        int h=3;
        for (int i = 0; i < n; i++,System.out.print("\n")) {
            for (int j = 0; j < i+1; j++,System.out.print(" ")) {
                if(i==3){
                     System.out.print(Arrays.toString(a[i][j]));
                }
               
            }
        }
    }
}