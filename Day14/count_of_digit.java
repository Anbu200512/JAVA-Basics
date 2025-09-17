public class count_of_digit{
    public static void main(String[] args) {
       System.out.print(countof(12389078)); 
    }
    static int countof(int n){
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        return count;
    }
}