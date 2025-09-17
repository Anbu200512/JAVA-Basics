public class thirtythree{
    public static void main(String args[]){
        pattern();
    }
    public static void pattern(){
        int input=5;
        for(int i=0;i<input;i++,System.out.print("\n")){
            for(int j=0;j<input;j++,System.out.print(" ")){
                if((i==j  || i+j==4) && j<=2 || i==2 && i+j==2){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
                
            }
        }
    }
}