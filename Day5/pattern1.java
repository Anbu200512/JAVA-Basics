public class pattern1{
    public static void main(String args[]){
        int input = 5;
        pattern(input);

    }
    public static void pattern(int input){
        for(int i=0 ; i<input;i++,System.out.print("\n")){
            for(int j=0;j<input;j++,System.out.print(" ")){
                if(i==j||i+j==input-1){
                    if(i<=input/2){
                        System.out.print(input-j);
                    }
                    else{
                        System.out.print(j+1);
                    }
                    
                } 
                else{
                    System.out.print(" ");
                }
            }
            //  for(int j=0;j<input;j++,System.out.print(" ")){
            //     if(i==j||i+j==input-1){
            //         System.out.print(input-j);
            //     } 
            //     else{
            //         System.out.print(" ");
            //     }
            // }
            
        }

    }
}