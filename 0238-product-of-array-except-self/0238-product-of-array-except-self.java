class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[]left=new int[nums.length];
        left[0]=1;
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
        }
        int p=1;
        int[]ans=new int[nums.length];
        for(int i = nums.length-1;i>=0;i--){
            ans[i] = left[i]*p;
            p*=nums[i];
        }
        return ans;
    }
}