public class singleDarray{
    public static void main(String args[]){
        int ar[]={10,20,30,40};
        arraypro(ar);
    }
    static void arraypro(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
            a[i]=a[i]*10;
        }
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
}