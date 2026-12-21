class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return helper(candidates,target,0);
    }
    public List<List<Integer>> helper(int[] candidates,int target,int start){
        if(target==0){
            List<List<Integer>> list = new ArrayList<>();
            list.add(new ArrayList<>());
            return list;
        }
        if (target < 0) {
            return new ArrayList<>();
        }
        ArrayList<List<Integer>> list = new ArrayList<>();
        for(int i = start;i<=candidates.length-1;i++){
           List<List<Integer>> small = helper(candidates, target - candidates[i], i);
           for (List<Integer> combination : small) {
                List<Integer> temp = new ArrayList<>(combination);
                temp.add(candidates[i]);
                list.add(temp);
            }
        }
        return list;
    }
}