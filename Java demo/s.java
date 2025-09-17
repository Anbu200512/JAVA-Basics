import java.util.Scanner ;
class s{
    public static void main(String Args[])
    {
        Scanner scan = new Scanner(System.in);
        String a =scan.nextLine();
        String b= scan.nextLine();
        String c = b;

        if(a.equals(c))
        {
            System.out.println( "a +b");
        }
        else{
            System.out.println( a +b);
        }

    }
}