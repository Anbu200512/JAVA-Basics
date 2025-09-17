public class dimond{
    public static void main(String args[]){
        one(5);
    }
    static void one(int n){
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
        for(int i=1;i<n;i++,System.out.print("\n")){
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print("  ");
            }
            for(int j=0;j<n-i;j++,System.out.print(" ")){
                System.out.print("* ");
            }
            for(int j=1;j<n-i;j++,System.out.print(" ")){
                System.out.print("* ");
            }
        }
    }
}