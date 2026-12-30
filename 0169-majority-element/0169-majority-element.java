class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int e =nums[0];
        int count=0;
        int c=0;
        int ans = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==e){
                count++;
            }
            else if(e<nums[i]){
                e=nums[i];
                count=1;
            }
            if(count>c){
                c=count;
                ans=nums[i];
            }
        }
        return ans;
    }
}