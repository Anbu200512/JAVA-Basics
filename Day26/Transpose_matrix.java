public class Transpose_matrix{
    public static void main(String args[]){
     int a[][]={{1,-2,3,-9},{5,6,-7,5},{9,-0,1,0}};  
        int[][] c=transpose(a);
     for (int i = 0; i < c.length; i++,System.out.print("\n")) {
         for (int j = 0; j < c[0].length; j++,System.out.print(" ")) {
             System.out.print(c[i][j]);
         }
     }
    }

    static int[][] transpose(int a[][]){
        int n= a.length;
        int m = a[0].length;
        int b[][] = new int[m][n];
        for (int i = 0; i <n; i++) {
            for (int j = 0; j < m; j++) {
                b[j][i]=-1*a[i][j];
            }
        }
        return b;
    }
}