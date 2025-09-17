import java.util.Scanner;
public class array3{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a=scan.nextInt();
        int[] box =new int[a];
        for(int i=0;i<=(a-1);i++){
            box[i] =scan.nextInt();
        }
        // System.out.println(box[4]);
    }
}