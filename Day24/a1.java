
import java.util.Scanner;

public class a1{
    public static void main(String[] args) {
        while(true){
            System.out.println("Enter the Number");
            Scanner scan = new Scanner(System.in);
            int a=scan.nextInt();
                if(a!=42){
                    System.out.println(a);
                }
                else{
                    break;
                }
        }
    }
}