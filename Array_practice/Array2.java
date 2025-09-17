public class Array2{
    public static void main(String args[]){
        array();
    }
    public static void array(){
        int[] nums={2,7,11,15,5,8};
        int sum=0;
        for(int i=0;i<nums.length;i++){
                sum=sum+nums[i];
            }
            System.out.print(sum);
        }
    }
