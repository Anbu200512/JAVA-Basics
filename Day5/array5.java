public class array5{
    public static void main(String[] args) {
        array();
    }
    public static void array(){
        int count=0;
        int[] nums={2,7,11,15,5,8,2};
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                    
                }
            }
        }
        System.out.println(count);
    }
}