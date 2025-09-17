public class uglynum{
    public static void main(String args[]){
        int n=6;
        while(n>0){
          int a=n/2;
          if(a==2 || a==3 || a==5){
            System.out.print("true");
          }
          else{
            n=a/2;
          }
        }
        // if(a==2 || a==3 || a==5){
        //     System.out.print("true");
        // }
        // else{
        //      while((a!=2 || a!=3 || a!=5 )){
        //    int b=a/2;
        //    if(b==2 || b==3 || b==5){
        //     System.out.print("true");
        //    }
        //    else{
        //      System.out.print("false");
        //    }
        // }
        
        // }
       

        // if(n/2==2 || n/2==3 || n/2==5 || n==1 ){
        //     System.out.print("true");
        // }
        // else{
        //     System.out.print("false");
        // }
        // System.out.print(n/2);
    }
}