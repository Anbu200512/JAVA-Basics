public class merge_sorted_array{
    public static void main(String Args[]){
      int nums1[] = {1,2,3,0,0,0};
      int nums2[] = {2,5,6};
      int m=3;
      int n=3;
      int k=nums1.length-1;
  
      for(int i=0;i<m-1;i++){
        for(int j=0;j<n-1;j++){
            if(nums1[i]<nums2[j]){
                nums1[k]=nums2[j];
                i--;
                k--;
            }
            else{
                nums2[j]=nums1[i];
                i--;
                k--;
            }
            System.out.print(nums1[i]);
        }
        
      }
      
    }
  }
