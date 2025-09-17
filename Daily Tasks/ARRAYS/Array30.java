
public class Array30{
    public static void main (String args[]){
        int input[]={1,2,3,4,5,6,7,8,9};
        System.out.print(array(input));
        // System.out.print(dummy(index));
    }
    static int array(int []input){
        int []a=new int [input.length];
        int index=0;
        for (int i = 0; i <input.length; i++) {
            if(input[i]%2==1){
                index=index*10+input[i];
            }
            
        }
        
        return dummy(index);
    }

    static int dummy(int index){
        int c=0;
        for ( int i=1; i<index ;i++){
            int digit=index%10;
            if(digit%i==0){
                c++;
            }
            if(c==2){
                c=c*10+digit;
            }
            index=index/10;
        }
        return c;
    }
}