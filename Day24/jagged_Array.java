
import java.util.Arrays;

public class jagged_Array{
    public static void main(String[] args) {
        // int[][] r=;
        display(array(4));
    }
    static int[][] array(int n){
        int x=n+n-1;
        int a[][] = new int[x][];
        int index=0;
        int val=3;
        for(int i=0; i<a.length-1; i++){
             a[index]=new int[i+1];
            for(int j=0; j < i+1 ; j++){
                a[index][j]=x;
                index++;
                x++;
            }
        }
        x--;
        return a;
    }
    static void display(int[][] a){
        for (int i = 0; i <a.length; i++) {
            for (int j = 0; j < a[i].length; j++,System.out.print("")) {
                System.out.print(a[i][j]);
            }
        }
    }
   
}