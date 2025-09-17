public class transpose_matrix{
    public static void main(String args[]){
        int a[][]={{5,3,1},{2,8,9},{4,7,5}};
        System.out.print(square(a));
    }

    static boolean  square(int a[][]){
        for(int i=0;i<a.length;i++){
            if(a.length==a[i].length){
                continue;
            }
            else{
                return false;
            }      
        }
        return true;
    }

    static boolean unit_mat(int a[][]){
        if(sq_mat(a)){
            for(int i=0;i<a.length;i++){
                for(int j=0;j<a.length;j++){
                    if(i!=j && a[i][j]==0){
                        continue;
                    }
                    else if(i==j && a[i][j]==s){

                    }
                }
            }
        }
        return false;
    }

    static boolean sq_mat(int[][] a) {
        
        return false;
        
    }
}
