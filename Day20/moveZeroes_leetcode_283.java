import java.util.Arrays;
public class moveZeroes_leetcode_283{
    public static void main(String args[]){
        int nums[]={73348,66106,-85359,53996,18849,-6590,-53381,-86613,-41065,83457,0};
       moveZero(nums);
    }
    static void moveZero(int nums[]){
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
        for(int j=0;j<nums.length;j++){
            nums[j]=a[j];
        }
        System.out.print(Arrays.toString(nums));
    }
}