public class pattern1{
    public static void main(String []Args)
    {
        pattern();
    }
    public static void pattern(){
        int n=5;
        char A='a';
        for(int i=0;i<n;i++,System.out.print("\n")){
            for(int j=0;j<n;j++,System.out.print("  ")){
                if(i==j || i+j==n-1){
                    if(i<=n/2){
                    System.out.print(j+1);
                    // A++;
                    }
                    else{
                        System.out.print(n-j);
                    }
                }
                else if (j==n-3 && i+j==2 || i==n-3 && i+j==2 || j==n-1 && i+j==6 || i==n-1 && i+j==6 ){
                    System.out.print(A);
                    A++;
                }
                // else if(j==n-3 && i+j==2){
                //     System.out.print("a");
                // }
                // else if(i==n-3 && i+j==2){
                //     System.out.print("b");
                // }
                // else if(j==n-1 && i+j==6){
                //     System.out.print("c");
                // }
                // else if(i==n-1 && i+j==6){
                //     System.out.print("d");
                // }
            }
        }
    }
}