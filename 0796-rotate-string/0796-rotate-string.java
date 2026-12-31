class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()){
            return false;
        }
        for(int i = 0;i<goal.length();i++){
            if(s.charAt(0)==goal.charAt(i)){
                boolean match = true;
                int j=0;
                int k=i;
                while(j<s.length()){
                    if(k==goal.length()){
                        k=0;
                    }
                    if(s.charAt(j)!=goal.charAt(k)){
                        match = false;
                    }
                    j++;
                    k++;
                }
                if(match){
                    return true;
                }
            }
        }
        return false;
    }
}