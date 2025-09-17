public class using_AND{
    public static void main(String args[]){
        and(62);
    }
    static void and(int n){
        if((n&1)==1){
            System.out.print("odd");
        }else{
             System.out.print("even");
        }

    }
}