public class fourtyfive{
    public static void main(String args[]){
        pattern();
    }
    public static void pattern(){
        int input=5;
        for(int i=0;i<input;i++,System.out.print("\n")){
            
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                if(j==0){
                    System.out.print("@ ");
                }
                else{
                    System.out.print("- ");
                }
                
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
                if(j==4){
                    System.out.print("@ ");
                }
                else{
                    System.out.print("0 ");
                // }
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