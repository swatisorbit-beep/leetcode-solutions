class Solution {
    public boolean isPowerOfTwo(int n) {
        int a=0;
        while(n>=Math.pow(2,a)){
            if(n==Math.pow(2,a)){
                return true;
            }
            a++;
        }
        return false;
    }
}
