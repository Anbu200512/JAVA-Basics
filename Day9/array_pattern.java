public class array_pattern{
    public static void main(String [] args){
        int[][] nums=new int[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if(i==j){
                    System.out.print(i);
                }
            }
        }
    }
}