class Solution {
    double  pow( double x, long n){
        if(n==0){
            return 1;
        }
        if(n==1){
            return x;
        }
        if(n<0){
            return 1/pow(x, n*-1);
        }
        double half = pow(x, n / 2);
        if(n%2 == 0){
            return half * half;
        }
        else {
            return half * half * x;
        }
}
    public double myPow(double x, int n) {
        // return Math.pow(x, n);// inbuild method
        return pow(x, n);
    }
}