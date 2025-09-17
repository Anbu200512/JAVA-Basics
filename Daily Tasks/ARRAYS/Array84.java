public class Array84{
    public static void main(String[] args) {
        String []s={"a","n","b","u"};
        String []r=array(s);
        display(r);
    }

    static String[] array(String[]s){
        int i=0;
        int j=s.length-1;
        while(i<=j){
            String temp = s[i];
            s[i] = s[j];
            s[j] = temp;   
            i++;
            j--;
        }
        return s;
    }

    static void display(String []s){
        for(int i=0 ; i<s.length;i++){
            System.out.print(s[i]+" ");
        }
    }
}