import java.util.Scanner;
public class leep{
    public static void main(String args[]){
        display();
    }
    static void display(){
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter the year in Number");
        leepornot(scan.nextInt());
    }
    static void leepornot(int year){
        if(year%4==0){
           System.out.print(year +" is a leep Year");
        }
        else{
            System.out.print(year+" is not a leep");
        }
    }
}