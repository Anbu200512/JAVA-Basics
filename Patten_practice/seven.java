public class seven{
    public static void main(String args[]){
        pattern();
    }
    public static void pattern(){
        int input=5;
        for(int i=0;i<input;i++,System.out.print("\n")){
            for(int j=0;j<input;j++,System.out.print(" ")){
                if(j==i||j+i==4 ||i==0 && j<=2 || i==input-1 && j>=2 || j==0 && i>=2 || j==input-1 && i<=2){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
                
            }
        }
    }
}