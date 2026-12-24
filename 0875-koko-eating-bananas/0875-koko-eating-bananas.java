class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;int max = Integer.MIN_VALUE;
        for(int x:piles){
            max = Math.max(max, x);
        }
        int start = 1;int end = max;int mid=-1;int ans=-1;
        while(start<=end){
            mid=start+(end-start)/2;
            double sum=0;
            for(int i=0;i<n;i++){
                sum+=(Math.ceil((double)piles[i]/(double)mid));
            }
            if(sum<=h){
                ans=mid;
                end=mid-1;
            }
            else start = mid+1;
        }
        return ans;
    }
}