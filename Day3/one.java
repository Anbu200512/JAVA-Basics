public class one{
    public static void main(String Args[])
    {
        int n=8;
        int mid = n/2;
        for(int i=0; i<n;i++,System.out.print("\n")){
            for(int j=0;j<n;j++,System.out.print(" ")){
                if( i+j==7 ||i==j || j==0 || j==n-1 ){
                   System.out.print("* ");
                }
                else{
                     System.out.print("  ");
                }
            }
            for(int j=0;j<i+1;j++)
            {
                System.out.print("* ");
            }
            
            
        }
    }
}