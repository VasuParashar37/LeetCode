class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int max = 0; int length=1; int start = -1;
        for(int i:set){
            if(!set.contains(i-1)){
                length=1;
                start = i;
                while(set.contains(start+1)){
                    length++;
                    start = start+1;
                }
                max = Math.max(length, max);
            }
        }
        return max;
    }
}