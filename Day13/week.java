import java.util.Scanner;
public class week{
    public static void main(String[] args) {
        display();
    }
    static void display(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Days in Number");
        System.out.print("Range between 1-7");
        week(scan.nextInt());
    }
    static void week(int n){
        if(n==1){
            System.out.print("Sunday");
        }
        else if(n==2){
            System.out.print("Monday");
        }
        else if(n==3){
            System.out.print("Tuesday");
        }
        else if(n==4){
            System.out.print("Wednesday");
        }
        else if(n==5){
            System.out.print("Thursday");
        }
        else if(n==6){
            System.out.print("Friday");
        }
        else if(n==7){
            System.out.print("Saturday");
        }
        else{
            System.out.print("give the proper input(Range between 1-7)");
        }
    }
}