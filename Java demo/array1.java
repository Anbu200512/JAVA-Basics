import java.util.Scanner;
public class array1{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] mark=new int[4];
        for(int i=0;i<=3;i++){
              mark[i]=scan.nextInt();
        }
        for(int i=0;i<=3;i++) {
                  System.out.println(mark[i]);
              }
        
    }
}