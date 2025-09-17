import java.util.Scanner;
public class array2{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int input = scan.nextInt();
        // int[] num = new int[10];
        for(int i=0;i<=10;i++){
            System.out.println( i+ " x "+ input+ " = " + i*input);
        }
        
    }
}