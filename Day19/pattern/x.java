public class x{
    public static void main (String args[]){
        right(5);
    }
    static void right(int n){
        int a=1;
        for(int i=0;i<n;i++,System.out.print("\n")){
            for(int j=0;j<n;j++,System.out.print(" ")){
                if( i+j==4 || i==j){
                     System.out.print(a);
                     a++;
                }
            }
        }
    }
}