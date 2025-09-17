public class fourtythree{
    public static void main(String args[]){
        pattern();
    }
    public static void pattern(){
        int input=5;
        for(int i=0;i<input;i++,System.out.print("\n")){
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print("  ");
            }
            for(int j=input;j>i;j--,System.out.print(" ")){
                System.out.print("# ");
            }
            for(int j=input;j>i;j--,System.out.print(" ")){
                System.out.print("# ");
            } 
        }
        for(int i=1;i<input;i++,System.out.print("\n")){
            for(int j=input;j>i;j--,System.out.print(" ")){
                System.out.print("  ");
            }
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print("# ");
            }
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print("# ");
            } 
        }
    }
}