public class four{
    public static void main(String[] args) {
        int n=3;
        pattern(n);


    }
    public static void pattern(int n){
        for(int i=0;i<=n;i++,System.out.print("\n")){
             for(int j=i;j<n;j++){
                System.out.print("  ");
            }

            for(int j=0;j<i;j++){
                System.out.print(i +" ");
            }
           
            for(int j=0;j<i+1;j++){
                System.out.print(i +" ");
                
            }
        }
        for(int i=n;i>0;i--,System.out.print("\n")){
             for(int j=0;j<=i+1;j++){
                System.out.print("  ");
            }

            for(int j=0;j<=n;j++){
                System.out.print(i +" ");
            }
           
            for(int j=0;j<=n;j++){
                System.out.print(i +" ");
                
            }
        }
        
    }
}