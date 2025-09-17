import java.util.Scanner;
 class oddeven{
    public static void main(String AArgs[]){
        Scanner scan = new Scanner(System.in);
        int salery = scan.nextInt();
        int age = scan.nextInt();
        if(salery>=20000 && age<=25)
        {
            System.out.println("eligible for geting loan");
            int amt=scan.nextInt();
            if(amt<=50000){
                System.out.println("loan granted");
            }
            else{
                System.out.println("max amt 50000 only");
            }
        }
        else{
                System.out.println("not eligible for getting loan");
            }
}
 }