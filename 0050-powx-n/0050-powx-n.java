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
        if(n%2 == 0){
            return pow(x * x, n/2);
        }
        else {
            return x * pow(x*x, n/2);
        }
}
    public double myPow(double x, int n) {
        // return Math.pow(x, n);// inbuild method
        return pow(x, n);
    }
}