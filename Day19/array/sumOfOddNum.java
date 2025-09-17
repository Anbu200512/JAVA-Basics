public class sumOfOddNum{
    public static void main(String args[]){
        int []ar={1,2,3,4,5,6,7,8,9};
         array(ar);
    }
    static void array(int ar[]){
        int count=0;
        int sum=0;
        for(int i=0;i<ar.length;i++){
            for(int j=0;j<ar[i];j++){
            
            if(ar[j]%i==0){
                count++;
            }
            }
            if(count==2){
            sum=sum+ar[i];
        }
        }
        
        System.out.print(sum);
    }
}