class Solution {
    public double myPow(double x, int n) {
        double base = x;
        long power = n;
        double ans = 1.0;
        if(x==1){
            return x;
        }
        boolean negative = power<0;
        if(negative){
            power=-power;
        }
        if(power>0){
            while(power>0){
                if((power & 1)==1){
                    ans*=base;
                }
                base*=base;
                power=power>>1;
            }
        }
        if(negative){
            return 1.0/ans;
        }
        return ans;
    }
}