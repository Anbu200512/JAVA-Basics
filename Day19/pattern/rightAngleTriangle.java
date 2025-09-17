public class rightAngleTriangle{
    public static void main (String args[]){
        right(5);
    }
    static void right(int n){
        for(int i=0;i<n;i++,System.out.print("\n")){
            for(int j=0;j<n-i;j++,System.out.print(" ")){
                System.out.print("  ");
            }
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print("* ");
            }
            for(int j=1;j<i+1;j++,System.out.print(" ")){
                System.out.print("* ");
            }
        }
    }
}