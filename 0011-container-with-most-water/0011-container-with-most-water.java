class Solution {
    public int maxArea(int[] height) {
        int i=0;int j=height.length-1;int len=0;int max=-1;
        while(i<j){
            len=(j-i)*Math.min(height[i], height[j]);
            max=Math.max(len, max);
            if(height[i]<=height[j])i++;
            else j--;
        }
        return max;
    }
}