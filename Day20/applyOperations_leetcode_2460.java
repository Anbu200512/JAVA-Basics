import java.util.Arrays;
public class applyOperations_leetcode_2460{
    public static void main(String args[]){
        int nums[]={0,1};
        System.out.print(Arrays.toString(applyOperation(nums)));
    }
    static int[] applyOperation(int nums[]){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                nums[i]=nums[i]*2;
                nums[i+1]=0;
            }
        }
        return moveZero(nums);
    }
    static int[] moveZero(int nums[]){
        int right=nums.length-1;
        int left=0;
        int a[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                a[right--]=0;
            }
            else if(nums[i]>0||nums[i]<0){
                a[left]=nums[i];
                left++;
            }
        }
         return a;
}
}