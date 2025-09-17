public class happynum{
    public static void main(String args[]){
        int n=4;
        int c=0;
        for(int i=0;i<n;i++){
            if(n<=99){
                int b=n%10;
                int a=n/10;
                if(a*a + b*b==1){
                    c=c+1;
                }
                else{
                    n =a*a + b*b;
                }
            }
            else if(n>=100){
               int d=n/10;
               int d1=d/10;
               int d2=d%10;
               int e=n%10;
               if(d1*d1 + d2*d2 + e*e==1){
                    c=c+1;
                }
                else{
                    n=d1*d1 + d2*d2 + e*e;
                }
        }
        else if(n>=1221){
            int f=n/10;
            int f1=f/10;
            int f2=f%10;
            int g=n%10;
            int g1=g/10;
            int g2=g%10;
            if(f1*f1 + f2*f2 + g1*g1 + g2*g2 == 1){
                 c=c+1;
            }
            else{
                    n=f1*f1 + f2*f2 + g1*g1 + g2*g2;
                }
        }
        
        }
        if(c==0){
            System.out.print("false");
        }
        else{
            System.out.print("true");
        }
    }
}

