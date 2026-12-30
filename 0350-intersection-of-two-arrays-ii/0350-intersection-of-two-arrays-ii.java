class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
    Arrays.sort(nums2);
    int n = Math.min(nums1.length,nums2.length);
    int[] in = new int[n];
    int i=0,j=0,k=0;
    while(i<nums1.length && j<nums2.length){
        if(nums1[i]>nums2[j] && nums1[i]!=nums2[j]){
            j++;
        }
        else if(nums1[i]<nums2[j] && nums1[i]!=nums2[j]){
            i++;
        }
        else if(nums1[i]==nums2[j]){
            in[k]=nums1[i];
            i++;
            j++;
            k++;
        }
    }
    return Arrays.copyOf(in, k);
    }
}