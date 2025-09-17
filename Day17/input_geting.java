import java.util.*;
public class input_geting{
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.print(input(scan.nextInt())); 
    }
    static int input(int x){
        return x*x;
    }    
}