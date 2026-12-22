class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";

        int[] countT = new int[128];
        int[] window = new int[128];

        for (char c : t.toCharArray()) countT[c]++;

        int need = 0;
        for (int x : countT) if (x > 0) need++;

        int have = 0, l = 0, resLen = Integer.MAX_VALUE;
        int[] res = {-1, -1};

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            window[c]++;
            if (countT[c] > 0 && window[c] == countT[c]) have++;

            while (have == need) {
                if (r - l + 1 < resLen) {
                    res[0] = l;
                    res[1] = r;
                    resLen = r - l + 1;
                }
                char leftChar = s.charAt(l);
                window[leftChar]--;
                if (countT[leftChar] > 0 && window[leftChar] < countT[leftChar]) have--;
                l++;
            }
        }

        return resLen == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }
}