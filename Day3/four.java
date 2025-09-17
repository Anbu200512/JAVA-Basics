public class four{
    public static void main(String Args[])
    {
        int n=5;
        //int mid = n/2;
        for(int i=0; i<n;i++){
            for(int j=0;j<n;j++){
                if( i==n-1 ||i==j || j==0){
                   System.out.print("* ");
                }
                else{
                     System.out.print("  ");
                }
             
            }
       System.out.println();
            
        }
    }
}