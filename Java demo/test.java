
import java.util.Scanner ;

class test{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        double score = scan.nextDouble();
        scan.nextLine();
        String subject = scan.nextLine();
        var a = (score/10);
        System.out.println("Name is "+ name);
        System.out.println("Score is "+ a +"/10");
        System.out.println("Subject is "+ subject);
    }
}
