class Solution {
    public boolean isPerfectSquare(int num) {
            long start=1;
            long end=num/2;
            boolean ans=false;
            if(num==1){
                ans=true;
            }
            else{
                while(end>=start){
                    long mid=start+(end-start)/2;
                    if(num>mid*mid){
                        start=mid+1;

                    }
                    else if(num<mid*mid){
                        end=mid-1;
                    }
                    else if(num==mid*mid){
                        ans=true;
                        break;
                    }
                }
            }
            return ans;
    }
}
