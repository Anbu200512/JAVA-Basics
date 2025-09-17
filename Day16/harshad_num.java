public class harshad_num{
    public static void main(String args[]){
        System.out.print(harshad(23));
    }
    static int harshad(int x){
        int sum=0;
        int a=-1;
        int b=x;
        while(x>0){
            int d=x%10;
            sum=sum+d;
            x=x/10;
        }
        // return sum;
        if(b%sum==0){
            return sum;
        }
        else{
            return a;
        }
    }
}