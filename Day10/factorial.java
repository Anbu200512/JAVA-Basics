public class factorial{
    public static void main (String args[]){
        System.out.print(facto("5"));
    }
    static long facto(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
       return fact;
    }
    static long facto(double n){
        int a=(int) n;
        int fact=1;
        int i=1;
        while(i<=a){
            fact=fact*i;
            i++;
        }
        return fact;
    }
    static int facto(char n){
        int a=n-'0';
        int fact=1;
        int i=1;
        do{
            fact=fact*i;
            i++;
        }
        while(i<=a);
        return fact;
    }
    static long facto(String n){
        int a=Integer.parseInt(n);
        int fact=1;
        int i=1;
        do{
            fact=fact*i;
            i++;
        }
        while(i<=a);
        return fact;
    }
    
    
}