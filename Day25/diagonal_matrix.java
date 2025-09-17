public class diagonal_matrix{
    public static void main(String args[]){
        int a[][] = {{1,0,0},{0,2,0},{0,0,3}};
        System.out.print(square(a));
    }
    static boolean  square(int a[][]){
        int count1 =0;
        int count2=0;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                    if(a[i][j]==0){
                        count1++;
                    }
                    else{
                        count2++;
                    }
            }
        }
        if(count1>count2){
            return true;
        }
        return true;
        }
    }
