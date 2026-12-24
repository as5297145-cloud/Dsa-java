class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> in = new ArrayList<>();
        return helper(1,k,n,in);
    }
    public List<List<Integer>> helper(int start,int k,int n,List<Integer> in){
        List<List<Integer>> list = new ArrayList<>();
        if(in.size()==k){
           list.add(new ArrayList<>(in));
           return list;
        }
        for(int i = start;i<=n;i++){
            in.add(i);
            list.addAll(helper(i+1,k,n,in));
            in.remove(in.size()-1);
        }
        return list;
    }
}