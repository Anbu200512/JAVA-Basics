public class string_palindrome{
    public static void main(String args[]){
       System.out.print(palin("abac"));
    }
    static boolean palin(String x){
        String sum="";
        String pal="";
        for(int i=x.length()-1;i>=0;i--){
            if(x.charAt(i)!='c'){
                sum=sum+x.charAt(i);
            } 
        }
        for(int j=sum.length()-1;j>=0;j--){
                pal=pal+sum.charAt(j);
        }
        if(sum.equals(pal)){
           return true;
        }
        else{
            return false ;
        }
    }
}