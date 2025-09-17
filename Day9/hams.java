public class hams{
    public static void main(String rgs[]){
        int n=370;
        int count=0;
        while(n>0){
            int a=n%10;
            int b=a*a*a;
             count=count+b;
             n=n/10;
        }
        System.out.print(count);
        
    }
}