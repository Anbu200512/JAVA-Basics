
public class Array33{
    public static void main (String args[]){
        int input[]={1,2,3,4,5,6,7,8,9};
        System.out.print(array2(input));
    }
    static int array(int []input){
        int []a=new int [input.length];
        int index=0;
        for (int i = input.length-1; i >=0; i--) {
                index=index*10+input[i];
        }
        return array2(index);
    }

    static int array2( int[] input){
        int index2=array(input);
        int c=0;
        for(int i=0;i<=index;i++){
           int digit = index%10;
           digit = digit*digit;
           c=c*10+digit;
           index=index/10;
        }
        return c;
    }
}