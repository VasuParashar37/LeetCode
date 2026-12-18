class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> count = new HashMap<>();
        int left = 0, maxFreq = 0, result = 0;int right=0;
        while(right<s.length()){
            char c = s.charAt(right);
            count.put(c, count.getOrDefault(c, 0) + 1);
            maxFreq = Math.max(maxFreq, count.get(c));

            // Window needs more than k replacements, so shrink it
            if ((right - left + 1) - maxFreq > k) {
                char leftChar = s.charAt(left);
                count.put(leftChar, count.get(leftChar) - 1);
                left++;
            }
            result = Math.max(result, right - left + 1);
            right++;
        }

        return result;
    }
}