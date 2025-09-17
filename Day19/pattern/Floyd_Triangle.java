public class Floyd_Triangle{
    public static void main(String args[]){
        array({1,2,3,4,5});
    }
    static int array(int []a){
        for(int i=0;i<=a.length;i++){
            for(int j=0;j<a.length;j++){
                if(j==0 || j==n-1){
                    System.out.print(i);
                }                       
                else{
                  int b=   a[i-1]+a[i];
                }
            }
        }
    }
}