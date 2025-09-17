public class array6{
    public static void main(String arg[]){
        array();
    }
    public static void array(){
        int max=0;
        // int a=nums[i];
        int[] nums={3,7,11,15,5,8,2};
        for(int i=0;i<nums.length;i++){
            if(max<nums[i]){
                max=nums[i];
            }
        }
        System.out.println(max);
    }
// public static void array2(int nums[]){
//     int max = 0;
//     for(int i=0;i<nums.length;i++){
//         if(max<nums[i]){
//             max =max+nums[i];
//         }
//     }
//     System.out.println(max);
// }

}