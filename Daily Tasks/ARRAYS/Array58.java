public class Array58{
    public static void main(String args[]){
        System.out.print(array(225));
           
    }
    static int array(int x){
        int sum=0;
        int p=1;
        while(x>0){
            int d=x%8;
            x=x/8;
            sum=sum+d*p;
            p=p*10;
        }
        return sum;
    }
}