class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length==0){
            return;
        }
        if(k>nums.length){
            k=k%nums.length;
        }
        int s=0;
        int e=nums.length-1;
        while(s<=e){
            int temp = nums[s];
            nums[s]=nums[e];
            nums[e]=temp;
            s++;
            e--;
        }
        int s1=0;
        int e1=k-1;
        int s2=k;
        int e2=nums.length-1;
        while(s1<=e1){
            int temp = nums[s1];
            nums[s1]=nums[e1];
            nums[e1]=temp;
            s1++;
            e1--;
        }
        while(s2<=e2){
            int temp = nums[s2];
            nums[s2]=nums[e2];
            nums[e2]=temp;
            s2++;
            e2--;
        }
    }
}