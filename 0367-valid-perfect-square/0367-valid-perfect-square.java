class Solution {
    public boolean isPerfectSquare(int num) {
        int s = 0;
        int e = num;
        if(num==1){
            return true;
        }
        while(s<=e){
            int mid = s + (e - s)/2;
            long sq = (long)mid*mid;
            if(sq>num){
               e=mid-1; 
            }
            else if(sq==num){
                return true;
            }
            else{
               s=mid+1;
            }
        }
        return false;
    }
}