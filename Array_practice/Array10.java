public class Array10{
    public static void main(String args[]){
        int[] nums={2,7,11,15,5,8,2};
        int sum=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]<nums[j]){
                    sum=nums[j];
                }
                else{
                    nums[j]=nums[i];
                }
                System.out.print(sum +" ");
            }
            
            }
            
            }
            
        }
