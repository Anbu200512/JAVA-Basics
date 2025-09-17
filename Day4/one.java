public class one{
    public static void main(String args[]){
        int input=5;
        // int n=input/2;
        for(int i =0;i<input;i++,System.out.print("\n")){
            for(int j=0;j<input;j++,System.out.print(" ")){
                if(i==2 || j==2 || j==0 && i<=2 || j==4 && i>=2 || i==0 && j>=2 || i==4 && j<=2 ){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }

             
            }
            // for(int j=0;j<input;j++,System.out.print(" ")){
            //     if(){
            //         System.out.print(" ");
            //     }
            //     else{
            //         System.out.print("  ");
            //     }
                
            // }
        }
    }
}