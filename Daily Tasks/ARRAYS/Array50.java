
public class Array50{
    public static void main(String args[]){
       array(4,7);
    }

    static String[][] array(int n,int z){
        String a[][]=new String[n][z];
        int  index=10;
        for(int i=0; i<n; i++){
            for(int j=0;j<(z-i)-i; j++){
                if(j%2==1){
                    a[i][j]=" + ";
                }
                else{
                    a[i][j]=index+" ";
                    index--;
                }
            }
        }
        String b[][]=new String[a.length][a[0].length];
         for(int i=0; i<a.length; i++,System.out.print("\n")){
            for(int j=0;j<a[0].length; j++,System.out.print(" ")){
                b[i][j] = a[i][j];
                if(b[i][j]!=null){
                    System.out.print(b[i][j]);
                }
                 
            }
         }
        return b;
    }
}