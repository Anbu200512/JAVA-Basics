public class lcm{
    public static void main(String args[]){
        System.out.print(lcmOf(20,22));
    }
    static int lcmOf(int n1,int n2){
        int sum=1;
        int max=0;

        for(int i=2;(n1>1 || n2>1);i++){
            if(n1%i==0 || n2%i==0){
                n1=n1/i;
                n2=n2/i;
                sum=sum*i;
                i--; 
                 }
        }
        
        return sum;
    }
}