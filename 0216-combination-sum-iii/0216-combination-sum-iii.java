class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        return helper(k,n,1);
    }
    public List<List<Integer>> helper(int k, int n, int start){
        if(n==0 && k==0){
            List<List<Integer>> list = new ArrayList<>();
            list.add(new ArrayList<>());
            return list;
        }
        if (n < 0 || k<0) {
            return new ArrayList<>();
        }
        ArrayList<List<Integer>> list = new ArrayList<>();
        for(int i = start;i<10;i++){
           List<List<Integer>> small = helper(k-1,n - i,i+1);
           for (List<Integer> combination : small) {
                List<Integer> temp = new ArrayList<>(combination);
                temp.add(i);
                list.add(temp);
            }
        }
        return list;
    }
}