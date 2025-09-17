public class compareTwoMatrix{
    public static void main(String[] args) {
        int A[][] = {{1,2,3},{4,5,6},{7,8,9}};
        int B[][] = {{1,3,5},{7,9,2},{4,6,8}};
        int c[][] = compare(A,B);
        for (int i = 0; i < c.length; i++,System.out.print("\n")) {
            for (int j = 0; j < c[0].length; j++) {
                System.out.print(c[i][j]+" ");
            }
        }
    }

    static int[][] compare(int A[][] , int B[][]){
        int Nmat[][] = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                Nmat[i][j] = A[i][j]*B[i][j] ;  
            }
        }
        return Nmat;
    }
}