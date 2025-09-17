import java.util.*;
public class leep_year{
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.println("Enter the Year : ");
       leepyear(scan.nextInt()); 
    }
    static void leepyear(int year){
        if((year%400==0) || (year%4==0)&&(year%100!=0)){
            System.out.print("leep Year");
        }
        else{
            System.out.print("Not a leep Year");
        }
    }    
}
