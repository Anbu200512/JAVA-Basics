public class Array61{
    public static void main(String args[]){
        int n=100111;
        int result=0;
        int power=2;
        while(n>0){
            int d=n%10;
            n=n/10;
            result = result+(power*d);
            power = power*2;
        }
        System.out.print(result);
    }
}