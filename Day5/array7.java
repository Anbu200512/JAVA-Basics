public class array7{
    public static void main(String args[]){
        array();
    }
    public static void array(){
        int[] nums={2,7,11,15,5,8,2};
        int max=-128;
        for(int i=0;i<nums.length;i++){
            if(max>nums[i]){
                System.out.println(nums[i]);
            }
        }
        System.out.println(max);
    }
}