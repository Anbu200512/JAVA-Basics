public class using_XOR{
    public static void main(String args[]){
        XOR(9);
    }
    static void XOR(int n){
        if((n^1)==n-1){
            System.out.print("odd");
        }else{
             System.out.print("even");
        }

    }
}