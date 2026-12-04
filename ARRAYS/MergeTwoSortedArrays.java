public class MergeTwoSortedArrays {
    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int l = m-1;
        int r = n-1;
        int p = (m + n) - 1;
        while(l >= 0 && r >= 0){
            if(nums1[l] > nums2[r]){
                nums1[p] = nums1[l];
                l--;
            }else{
                nums1[p] = nums2[r];
                r--;
            }
            p--;
        }

        while(l >= 0){
            nums1[p] = nums1[l];
            l--;
            p--;
        }

        while(r >= 0){
            nums1[p] = nums2[r];
            r--;
            p--;
        }
        return nums1;
    }
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,0,0,0};
        int m = 3;
        int[] nums2 = {2,4,5};
        int n = 3;
        System.out.println(java.util.Arrays.toString(merge(nums1,m,nums2,n)));
    }
}
