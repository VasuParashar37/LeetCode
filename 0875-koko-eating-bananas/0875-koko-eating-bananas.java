class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;
        for(int i:piles)
            max=Math.max(max, i);
        int start=1;int end=max;long timeTaken;
        while(start<=end){
            int mid=start+(end-start)/2;
            timeTaken=0;
            for(int i:piles)
                timeTaken=timeTaken+(int)Math.ceil((double)i/(double)mid);
            if(timeTaken<=h)
                end=mid-1;
            else start=mid+1;
        }
        return start;
    }
}