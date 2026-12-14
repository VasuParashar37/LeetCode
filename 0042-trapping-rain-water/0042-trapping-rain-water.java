class Solution {
    public int trap(int[] height) {
        int[]left=new int[height.length];
        int[]right=new int[height.length];
        int leftMax=-1;int rightMax=-1;int ans=0;
        for(int i=0;i<height.length;i++){
            left[i]=Math.max(height[i], leftMax);
            leftMax = left[i];
            right[(height.length-1)-i] = Math.max(height[(height.length-1)-i], rightMax);
            rightMax = right[(height.length-1)-i];
        }
        for(int i=0;i<height.length;i++){
            ans=ans+(Math.min(left[i], right[i])-height[i]);
        }
        return ans;
    }
}