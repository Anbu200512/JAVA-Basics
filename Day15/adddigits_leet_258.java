public class adddigits_leet_258{
    public static void main (String args[]){
        System.out.print(adddigits(38));

    }
    static int adddigits(int num){
        int sum=0;
        if(sum>9){
            while(num>0){
                int a=num%10;
                sum=sum+a;
                num=num/10;
            }
        }
         return sum;
    }
}