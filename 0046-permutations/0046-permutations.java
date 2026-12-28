class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        helper(nums,used,ans,current);
        return ans;
    }
    public void helper(int[] nums,boolean[] used,List<List<Integer>> ans,List<Integer> current){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i = 0;i<nums.length;i++){
            if(!used[i]){
                current.add(nums[i]);
                used[i]=true;
                helper(nums,used,ans,current);
                current.remove(current.size()-1);
                used[i]=false;
            }
        }
    }
}