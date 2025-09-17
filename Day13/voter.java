import java.util.Scanner;
public class voter{
    public static void main(String args[]){
        display();
    }
    static void display(){
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter the Age in Number");
        vote(scan.nextInt());
    }
    static void vote(int age){
        if(age>=18){
            System.out.print("eligible for voting"); 
        }
        else{
            int a=18-age;
            System.out.println("not eligible for voting");
            System.out.print("you can apply the voter card after "+a+" years");
            
        }
    }
}