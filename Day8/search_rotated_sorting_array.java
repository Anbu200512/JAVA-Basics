public class search_rotated_sorting_array{
    public static void main(String Args[]){
        int nums[] = {4,5,6,7,0,1,2};
        int target = 3;
        for(int i=0;i<nums.length;i++){
            // for(int j=i+1;j<nums.length;j++){
                if(nums[i]==target){
                    System.out.print(i);
                }
            // }
        }
    }
}