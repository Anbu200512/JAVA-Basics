public class incrementNum{
    public static void main(String args[]){
        increment(5);
    }
    static void increment(int n){
        int a=1;
        for(int i=0;i<n;i++,System.out.print("\n")){
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print(a);
                a++;
            }
        }
    }
}