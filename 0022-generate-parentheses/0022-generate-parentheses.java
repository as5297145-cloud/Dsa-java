class Solution {
    public List<String> generateParenthesis(int n) {
        String s = "";
        List<String> st = new ArrayList<>();
        helper(n,n,n,s,st);
        return st;
    }
    public void helper(int n,int l,int r,String s,List<String> st){
        if(l==0 && r==0){
            st.add(s);
            return;
        }
        if(l>0){
            helper(n,l-1,r,s+"(",st);
        }
        if(r>l){
            helper(n,l,r-1,s+")",st);
        }
    }
}