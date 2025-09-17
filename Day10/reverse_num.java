public class reverse_num{
    public static void main (String args[]){
        System.out.print(reverse("456"));
    }
    static int reverse(int n){
        int sum=0;
       while(n>0){
        int a=n%10;
            sum=sum*10+a;
            n=n/10;
       }
       return sum;
    }
    static long reverse(double n){
        int i=(int)n;
        int sum=0;
       while(i>0){
        int a=i%10;
            sum=sum*10+a;
            i=i/10;
       }
       return sum;
    }
    static long reverse(String n){
        int i=Integer.parseInt(n);
        int sum=0;
       while(i>0){
        int a=i%10;
            sum=sum*10+a;
            i=i/10;
       }
       return sum;
    }
    static long reverse(double n){
        int i=Integer.parseInt(n);
        int sum=0;
       while(i>0){
        int a=i%10;
            sum=sum*10+a;
            i=i/10;
       }
       return sum;
    }
}