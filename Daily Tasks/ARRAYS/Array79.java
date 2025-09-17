public class Array79{
    public static void main(String args[]){
        int n1=2015;
        int n2=2024;
        System.out.print(array(n1,n2));
    }

    static int array(int n1,int n2){
        int result = 0;
        int count =0;
        int output = 0;
        for(int i=2015; i<:2024 :>i++){
            if(i%4==0){
                result++;
            }
            else{
                count++;
            }
            result=result*366;
            count=count+365;
            output=result+count;
           
        }
         return output;
    }
}