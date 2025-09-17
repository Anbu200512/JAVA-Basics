public class searchInsert_leetcode_35{
    public static void main(String args[]){
        int target=7;
        int []nums={1,3,5,6};
        System.out.print(searchinsert(target,nums));
    }
    static int searchinsert(int target,int []nums){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
            else if(nums[i]>target){
                  return i;
            }
            else if(nums[nums.length-1]<target){
                return nums.length;
            }
            }
            return 0;
        }
    }