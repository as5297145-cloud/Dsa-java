class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;
        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                if(c-'0'>a){
                    b=a;
                    a=c-'0';
                }
                else if(c-'0'==a){
                    continue;
                }
                else if(c-'0'<a && c-'0'>b){
                    b=c-'0';
                }
            }
        }
        return b;
    }
}