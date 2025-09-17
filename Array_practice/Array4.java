public class Array4{
    public static void main(String args[]){
        int[] nums={2,7,11,15,5,8};
        int sum=0;
        for(int i=0;i<nums.length;i++){
                if(i%2==1){
                    sum=sum+nums[i];
                }
            }
            System.out.print(sum);
            }
            
        }
