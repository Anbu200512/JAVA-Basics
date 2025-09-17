import java.util.Scanner;
public class for_loop3{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the range from");
        int a=scan.nextInt();
        System.out.println("enter the range to");
        int b=scan.nextInt();
        System.out.println("enter the num divible by");
        int c=scan.nextInt();
        System.out.println("enter the num divible by");
        int d=scan.nextInt();
        for(int i=a;i<=b;i++){
            if(i%c==0 && i%d==0){
                System.out.println(i);
            }
        }
    }
}