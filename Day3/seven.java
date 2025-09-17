public class seven{
    public static void main(String Args[])
    {
        int n=5;
        //int mid = n/2;
        for(int i=0; i<n;i++,System.out.print("\n")){
            for(int j=0;j<i-1;j++,System.out.print(" ")){
                if( i==0|| j==n-1 || i==j ){
                   System.out.print("* ");
                }
                else{
                     System.out.print("  ");
                }
            }
            
            
        }
    }
}