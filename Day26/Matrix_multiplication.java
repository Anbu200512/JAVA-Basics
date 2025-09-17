public class Matrix_multiplication{
    public static void main(String args[]){
     int a[][]={{1,2,0},{3,1,5}};
     int a1[][]={{8,3,1},{2,4,1},{5,3,1}};   
        int[][] c=matrix(a,a1);
     for (int i = 0; i < c.length; i++,System.out.print("\n")) {
         for (int j = 0; j < c[0].length; j++) {
             System.out.print(c[i][j]+" ");
         }
     }
    }

    static int[][] matrix(int a[][],int[][] a1){
        int n= a.length;
        int m = a[0].length;
        int b[][] = new int[n][m];
        
        for (int i = 0; i <n; i++) {
            for (int j = 0; j < a[i].length; j++) {
                b[i][j]=a[i][j]*a1[i][j];
            }
        }
        return b;
    }
}