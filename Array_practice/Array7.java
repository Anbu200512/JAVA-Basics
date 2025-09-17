public class Array7{
    public static void main(String args[]){
        int[] nums={2,7,11,15,5,8};
        int sum=0;
        for(int i=0;i<nums.length;i++){
                if(nums[i]==7||nums[i]==2||nums[i]==11||nums[i]==5){
                    sum=sum+nums[i];
                }
            }
            System.out.print(sum);
            }
            
        }
