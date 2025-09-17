public class jaggedArray{
    public static void main (String args[]){
       System.out.print(array(3));
    }

    static int[][] array(int n){
         int[][] array1 = new int[n][];
         array1[0] = new int[3];
         array1[1] = new int[4];
         array1[2] = new int[2];
         int count = 0;
        for (int i = 0; i < array1.length; i++){
            for (int j = 0; j < array1[i].length; j++){
                array1[i][j] = count++;
            }
        }

        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++)
                System.out.print(array1[i][j] + " ");
            System.out.println();
        }
        return array1;
    }
}