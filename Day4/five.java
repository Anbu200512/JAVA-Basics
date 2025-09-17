public class five{
    public static void main(String[] args) {
        int n=4;
        pattern(n);
    }
    public static void pattern(int n){
        char a='a';
        for(int i=0;i<n;i++,System.out.print("\n")){
            for(int j=0;j<i+1;j++,System.out.print(" ")){
                System.out.print(a+" ");
                a++;
            }
        }
    }
}