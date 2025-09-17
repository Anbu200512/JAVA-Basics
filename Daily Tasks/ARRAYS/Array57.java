public class Array57{
    public static void main(String args[]){
        String r[][]=array(4,7);
        display(r);
    }
    static String[][] array(int n,int z){
        int y=4;
        char x = 'A';
        String[][] a=new String[n][z];
        for(int i=0; i<n; i++){
            for(int j=0; j<z-i-i; j++){
                if(j%2==0){
                    a[i][j]=""+y;
                }
                else{
                    a[i][j]=""+x;
                    x++;
                }
            }
            y--;
        }  
        return a;
    }

    static void display(String[][] a){
        int z=7;
        String temp="0";
        String [][]nums = new String[a.length][a[0].length];
        for(int i=0; i<a.length;i++,System.out.print("\n")){
            for(int j=0; j<a[0].length; j++,System.out.print(" ")){
                if(a[i][j]!=null){
                    System.out.print(a[i][j]);
                }
            }
        }
    }
}