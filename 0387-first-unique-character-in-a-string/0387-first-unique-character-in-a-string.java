class Solution {
    public int firstUniqChar(String s) {
        if(s.length()==1){
            return 0;
        }
        int c = -1;
        for(int i=0;i<s.length();i++){
            for(int j=0;j<s.length();j++){
                if(i==j){
                    continue;
                }
                if(s.charAt(i)!=s.charAt(j)){
                    c=i;
                }
                else{
                    c=-1;
                    break;
                }
            }
            if(c!=-1){
                break;
            }
        }
        return c;
    }
}