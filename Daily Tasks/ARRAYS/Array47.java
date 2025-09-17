public class Array47{
    public static void main(String args[]){
       array(4);
    }

    static int[][] array(int n){
        int a[][]=new int[n][n];
        int  index=1;
        for(int i=0; i<n; i++,System.out.print("\n")){
            for(int j=0; j<i+1; j++,System.out.print(" ")){
                    System.out.print(" ");       
            }

            for(int j=0;j<n; j++,System.out.print(" ")){
                a[i][j]=index;
                index++;
                    System.out.print(a[i][j] +" ");       
            }
        }
        return a;
    }
}