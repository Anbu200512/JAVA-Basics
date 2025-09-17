public class thirdMax{
    public static void main(String []args){
        int []nums = {2,2,3,1};
        int a[]=new int[nums.length-1];
        int dup=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]!=nums[i+1]){ 
                a[dup++]=nums[i];
                }
                System.out.print(a[i]);
        }
        // a[dup++]=nums[nums.length-1];
        // for(int k=0;k<dup;k++){
        //     System.out.print(a[k]);
        // }
        int temp=0;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                   temp=a[i];
                   a[i]=a[j];
                   a[j]=temp;
                }
            } 
            System.out.print(a[i]);
        }
        
        // if(nums.length>2){
        //     System.out.print(nums[2]);
        // }
        // else{
        //     System.out.print(nums[0]);
        // } 
    }
    
    
}