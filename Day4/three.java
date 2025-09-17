public class three{
    public static void main(String args[]){
        int n=6;
        int num=0;
        for(int i=1;i<n;i++,System.out.print("\n")){
            // for(int j=1;j<=n-i;j++,System.out.print(" ")){
            //     System.out.print(j);
            // }
            for(int j=0;j<i;j++,System.out.print(" ")){
                if(i%2==0){
                 System.out.print(num +" "); 
               num++;
                }
               
            }
            
        }
    
        // for(int i=1;i<n;i++,System.out.print("\n")){
        //     for(int j=0;j<i+1;j++,System.out.print(" ")){
        //         System.out.print(j);
        //     }
        // }
         
        
        
    }
}