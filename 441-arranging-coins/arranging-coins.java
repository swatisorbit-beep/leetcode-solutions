class Solution {
    public int arrangeCoins(int n) {
        long k=0;
        int s=0;
        for(int i=1;i<=n;i++){
            k=k+i;
            if(k>n){
                s=i-1;
                break;
            }
            else if(k==n){
                s=i;
                break;
            }
        }
        return s;
    }
}