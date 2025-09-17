public class third_max{
    public static void main(String args[]){
        int []nums={-100,-98,-1,2,3,4};
         int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        int tmax=Integer.MIN_VALUE;
        // int maxsign=1;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]>max){
               tmax=smax;
                smax=max;
                max=nums[i];
                //  return a[i];
            }
            else if(nums[i]<max && nums[i]>smax){
                tmax=smax;
                smax=nums[i];
            }
            else if(nums[i]<smax && nums[i]>tmax){
                tmax=nums[i];
            }                           
           
         }
        System.out.print(max*smax*tmax);
  }
}
   
    