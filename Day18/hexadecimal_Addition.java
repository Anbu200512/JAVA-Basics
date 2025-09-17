public class hexadecimal_Addition{
    public static void main (String args[]){
        String a="abc";
        String b="1fe";
        System.out.print(addtwo(a,b));
    }
    static String inttoChar(int n){
        switch(n){
            case 10:
                return "a";
            case 11:
                return "b";
        
            case 12:
                return "c";

            case 13:
                return "d";
        
            case 14:
                return "e";
           
            case 15:
                return "f";
            
            default:
                return n+"";

        }
    }
    static int chartoint(char n){
        switch(n){
            case 'a':
                return 10;
            case 'b':
                return 11;
        
            case 'c':
                return 12;

            case 'd':
                return 13;
        
            case 'e':
                return 14;
           
            case 'f':
                return 15;
            
            default:
                return n-'0';

        }
    }

    static String addtwo(String a,String b){
        int carry=0;
        String sum="";
        int alen=a.length()-1;
        int blen=b.length()-1;
        while(alen>=0 || blen>=0){
            char d1=a.charAt(alen);
            char d2=b.charAt(blen);
            int a1=chartoint(d1);
            int b1=chartoint(d2);
            int c=(a1+b1+carry);
            int r=c%16;
            carry=c/16;
            sum=inttoChar(r)+sum;
            alen--;
            blen--;
        }
        if(carry>0)
        sum=inttoChar(carry)+sum;
        return sum;

    }



}