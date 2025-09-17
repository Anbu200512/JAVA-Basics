public class  maximumProduct{
    public static void main(String[] args){
        int nums[]={1,2,3};
         for (int i = 0; i<=nums.length; i++){
            if(nums[i]>=nums[i+1]){
                int temp=nums[i];
                nums[i]=nums[i+1];
                nums[i+1]=temp;
            }
            System.out.print(nums[i]);
        }
    }
}