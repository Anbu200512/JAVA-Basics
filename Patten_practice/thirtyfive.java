public class thirtyfive{
    public static void main(String args[]){
        pattern();
    }
    public static void pattern(){
        int input=5;
        for(int i=0;i<input;i++,System.out.print("\n")){
            for(int j=5;j>i;j--,System.out.print(" ")){
                    System.out.print("# ");
            }
        }
    }
}