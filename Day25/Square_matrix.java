public class Square_matrix{
    public static void main(String args[]){
        int a[][] = {{1,2},{2,8}};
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
    }
