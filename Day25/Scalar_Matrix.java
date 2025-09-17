public class Scalar_Matrix{
    public static void main(String args[]){
        int a[][] = {{1,0,0},{0,1,0},{0,0,1}};
        System.out.print(square(a));
    }
    static boolean  square(int a[][]){
        int d=a[0][0];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(i==j){
                    a[i][j]=d;
                }   
            }
        }
        return false;
    }
}
