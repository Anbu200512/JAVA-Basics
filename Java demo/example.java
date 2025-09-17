import java.util.Scanner;
public class example{
    public static void main(String args[])
    {   
    Scanner scan = new Scanner(System.in);
    int input = scan.nextInt();
    int sum= 0;
       for(int i=1;i<=input*2;i++){
        if(i%2==1){
            sum=sum+i;
            System.out.println(i +" ");
        }
       }
        System.out.println(sum +" ");
    }
}