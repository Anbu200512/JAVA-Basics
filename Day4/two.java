public class two{
    public static void main(String args[]){
        int input=5;
        int mid = input/2;
        for(int i=0;i<input;i++,System.out.print("\n")){
            for(int j=0;j<input;j++,System.out.print(" ")){
                if(i==2 || j==2 || j==i || j+i==4){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
        }
    }
}