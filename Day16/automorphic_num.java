public class automorphic_num{
    public static void main(String args[]){
        int n=25;
        int out=n*n;
        digitlen(n,out);
        // System.out.println(out);    
    }
    static void digitlen(int n,int out){
        int x=n;
        int c=0;
        int sum=0;
        int p=1;
        while(n>0){
            n=n/10;
            c++;
        }
        for(int i=0;i<c;i++){
            int d=out%10;
            sum=sum+d*p;
            p=p*10;
            out=out/10;
        }
        //System.out.println(sum);
        if(sum==x){
            System.out.print("automorphic num");
        }
        else{
            System.out.print("not a automorphic num");
        }
    }
}