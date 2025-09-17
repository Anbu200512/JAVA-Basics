public class singleNumber{
    public static void main(String[] args) {
        int nums[] = {4,9};
        int b=0;
        int temp=0;
        if(nums.length>1){
            for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]>nums[j]){
                   temp=nums[i];
                   nums[i]=nums[j];
                   nums[j]=temp;
                }
            } 
            // System.out.print(nums[i]);
            if(nums[nums.length-1]==nums[nums.length-2]){
                for (int k = 0; k < nums.length; k++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i]!=nums[j]){
                    b=nums[i];
                }   
            }
        }
            }
            else{
                for (int k = 0; k < nums.length; k++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i]!=nums[j]){
                    b=nums[j];
                }   
            }
        }
            }
            
        }
        System.out.print(b);
        }
        else{
            System.out.print(nums[0]);
        }
         
    }
}