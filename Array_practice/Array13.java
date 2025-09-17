public class Array13{
    public static void main(String args[]){
        int[] nums={2,7,11,15,5,8,2};
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[nums.length-1]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
            System.out.print(nums[i]+" ");
            }
            }
        }
