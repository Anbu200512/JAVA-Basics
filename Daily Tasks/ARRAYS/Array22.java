
public class Array22{
    public static void main (String args[]){
        int input[]={1,2,3,4,5,6,7,8,9};
        System.out.print(array(input));
    }
    static int array(int []input){
        int sum=0;
        for (int i = 0; i < input.length; i++) {
            if(i%2==0){
                 sum=sum+input[i];
            }
           
        }
        return sum;
    }
}