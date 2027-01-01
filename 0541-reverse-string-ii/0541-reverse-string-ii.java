class Solution {
    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        for(int start = 0; start < arr.length; start += 2*k){
            int i = start;
            int j = Math.min(start + k - 1, arr.length - 1);
            while(i<j){
               char t = arr[i];
               arr[i]=arr[j];
               arr[j]=t;
               i++;
               j--;
            }
        }
        String st = new String(arr);
        return st;
    }
}