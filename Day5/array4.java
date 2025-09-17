public class array4{
    public static void main(String[] args) {
        array();
    }
    public static void array(){
        int sum=0;
        int[] nums={2,7,11,15,5,5,8};
        for(int i=0;i<nums.length;i++){
            if(nums[i]%1==1 && nums[i]%nums[i]==1){
                sum=sum+nums[i];
            }
        }
        System.out.println(sum);
    }
}