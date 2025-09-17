public class sum_of_digits{
    public static void main(String args[]){
       sumof(1234);
    }
    static void sumof(int x){
        int sum=0;
        while(x>0){
            int digit = x%10;
            x=x/10; 
            sum=sum+digit; 
        }
           
        System.out.print(sum);
        
    }
    // static void sumof(){
    //     int []input = {1,3,2,2};
    //     int sum=0;
    //    for(int i=0;i<=input.length-1;i++){
    //     sum=sum+input[i];
    //    }
    //    System.out.print(sum);
    // }
    
}