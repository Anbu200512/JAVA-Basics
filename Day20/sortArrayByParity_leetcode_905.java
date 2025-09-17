import java.util.Arrays;
public class sortArrayByParity_leetcode_905{
    public static void main(String args[]){
        int nums[]={0};
        System.out.print(Arrays.toString(sortArrayByParity(nums)));
    }
    static int[] sortArrayByParity(int nums[]){
        int a[]=new int[nums.length];
        int len =nums.length-1;
        int index=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                a[index]=nums[i];
                index++;
            }
            else if(nums[i]%2==1){
                a[len]=nums[i];
                len--;
            }
        }
        return a;
    }
}