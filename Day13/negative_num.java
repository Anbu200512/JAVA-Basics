public class negative_num{
    public static void main(String args[]){
        int []nums={1,2,-3,8,-6,-9,5};
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                System.out.print(nums[i]+" ");
            }
        }
    }
}