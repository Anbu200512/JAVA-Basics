
public class Array28{
    public static void main (String args[]){
        int input[]={1,2,3,4,5,6,7,8,9};
        System.out.print(array(input));
    }
    static int array(int []input){
        int []a=new int [input.length];
        int index=0;
        for (int i = input.length-1; i >=0; i--) {
            if(input[i]%2==1){
                index=index*10+input[i];
            }
            
        }
        
        return index;
    }
}