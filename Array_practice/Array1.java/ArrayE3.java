public class ArrayE3{
    public static void main(String args[]){
        array();
    }
    public static void array(){
        int[] nums={3,3};
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==6){
                    System.out.print(i);
                    System.out.print(j);
                }
            }
        }
    }
}