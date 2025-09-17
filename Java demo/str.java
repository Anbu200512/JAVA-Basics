import java.util.Scanner;
class str{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        if(a<35)
        {
            System.out.println("you will get vidio game");
        }
        else if(a<60)
        {
            System.out.println("you will get iphone");
        }
        else if(a<90)
        {
            System.out.println("you will get macbook");
        }
        else{
            System.out.println("you will get whatever youy want");
        }
    }
}