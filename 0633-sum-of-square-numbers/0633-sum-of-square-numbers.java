class Solution {
    public boolean judgeSquareSum(int c) {
        for(int i = 0;i<=(int)Math.sqrt(c);i++){
            int s = 0;
            int e = (int)Math.sqrt(c);   
            while(s<=e){
                int mid = s + (e-s)/2;
                long s1 = (long)i*i;
                long s2 = (long)mid*mid;
                if((s1 + s2) == c){
                   return true;
                }
                else if((s1 + s2)>c){
                   e = mid-1;
                }
                else{
                    s=mid+1;
                }
                
            }  
        }
        return false;
    }
}