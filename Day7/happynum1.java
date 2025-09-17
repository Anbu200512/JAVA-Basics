public class happynum1{
    public static void main(String args[]){
        int n=1221;
        
        while(n!=1 && n>4){
            int sum=0;
            while(n>0){
            int digit=n%10;
            sum=sum+(digit*digit);
            n=n/10;
            
        } 
        n=sum;
        // System.out.println(n);
            }
            if(n!=1 && n<10){
                System.out.print("false");
            }
            else{
                System.out.print("true");
            }
        
        
        
    }
}

