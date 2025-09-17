
import java.util.Arrays;

public class mergeSortedArray{
    public static void main(String[] args) {
        int nums1[]={1,2,3,0,0,0};
        int nums2[]={2,5,6};
        System.out.print(Arrays.toString(merge(nums1,nums2)));
    }
    static int[] merge(int nums1[],int nums2[]){
        int ind=3;
        for(int i=0;i<nums1.length-1;i++){
            
            for(int j=0;j<nums2.length-1;j++){
                if(nums1[i]==0){
                    nums1[ind]=nums2[j]; 
                    ind++;  
                }
            }
            
        }
        return nums1;
    }
    // static int sorting(int nums1[]){
    //     for
    // }
}
