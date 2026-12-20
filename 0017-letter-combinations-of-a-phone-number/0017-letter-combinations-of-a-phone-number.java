class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add("");
            return list;
        }
        int d = digits.charAt(0) - '0';
        ArrayList<String> list = new ArrayList<>();
        if(d==7){
            for(int i = (d-2)*3;i<=(d-1)*3;i++){
                char ch = (char)('a' + i);
                List<String> small = letterCombinations(digits.substring(1));
                for (String s : small) {
                    list.add(ch + s);
                }
            }
        }
        else if(d==8){
            for(int i = ((d-2)*3)+1;i<=(d-1)*3;i++){
                char ch = (char)('a' + i);
                 List<String> small = letterCombinations(digits.substring(1));
                for (String s : small) {
                    list.add(ch + s);
                }
            }
        }
        else if(d==9){
            for(int i = ((d-2)*3)+1;i<=((d-1)*3)+1;i++){
                char ch = (char)('a' + i);
                 List<String> small = letterCombinations(digits.substring(1));
                for (String s : small) {
                    list.add(ch + s);
                }
            }
        }
        else{
            for(int i = (d-2)*3;i<(d-1)*3;i++){
                char ch = (char)('a' + i);
                 List<String> small = letterCombinations(digits.substring(1));
                for (String s : small) {
                    list.add(ch + s);
                }
            }
        }
        return list;
    }
}