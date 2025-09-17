public class even_odd{
    public static void main(String args[]){
        oddeven(5);
    }
    static void oddeven(int n){
        if(n%2==0){
            System.out.print("even");
        }
        else{
            System.out.print("odd");
        }
    }
    static void oddeven(double x){
        int n=(int) x;
        if(n%2==0){
            System.out.print("even");
        }
        else{
            System.out.print("odd");
        }
    }
    static void oddeven(char x){
        int n=x-'0';
        if(n%2==0){
            System.out.print("even");
        }
        else{
            System.out.print("odd");
        }
    }

}