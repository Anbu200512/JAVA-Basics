// import java.util.Arrays;
// import java.util.Scanner;
public class printArraymatrix{
    public static void main(String args[]){
       array(3);
    }
    static int[][] array(int n){
        // Scanner scan=new Scanner(System.in);
        int a[][]=new int[n][n];
        int  index=1;
        for(int i=0; i<n; i++){
            for(int j=0;j<n; j++){
                a[i][j]=index;
                index++;
                if(i==j || i+j==2){
                    System.out.print(a[i][j] +" ");
                    
                }
                else{
                    System.out.print("  ");
                }
               
            }
             System.out.println(" ");
        }
        return a;
    }
}