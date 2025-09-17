public class reverseString_leetcode_344{
    public static void main(String[] args) {
        String s[] = {"a","s","e","j","t"};
        array(s);
    }
    
    static void array(String []s){
        int left =0;
        int right = s.length-1;
        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < 10; j++) {
                int temp=s[i];
                s[i]=s[j];
                s[j]=temp;
            }
            System.out.print(s[i]);
        }
        
    }
}