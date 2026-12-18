class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] arr=new int[2];
        for(int i=0;i<numbers.length-1;i++){
            int start=i+1;
            int end=numbers.length-1;
            while(end>=start){
               int mid=start+(end-start)/2;
               int sum=numbers[i]+numbers[mid];
               if(sum>target){
                  end=mid-1;
               }
                else if(sum<target){
                  start=mid+1;
                }
                else{
                  arr[0]=i+1;
                  arr[1]=mid+1;
                  break;
                }
            }
            
        }
     return arr;
    }
}