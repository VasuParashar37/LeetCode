class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())return false;
        Map<Character, Integer>map=new HashMap<>();
        char[]chr = s1.toCharArray();
        for(char ch:chr)
            map.put(ch, map.getOrDefault(ch,0)+1);
        Map<Character, Integer>copy=new HashMap<>(map);
        int i=0;int j=i+s1.length()-1;
        while(j<s2.length()){
            for(int k=i;k<=j;k++){
                if(map.containsKey(s2.charAt(k))){
                    map.put(s2.charAt(k),map.get(s2.charAt(k))-1);
                    if(map.get(s2.charAt(k))==0)
                        map.remove(s2.charAt(k));
                }
            }
            if(map.isEmpty())return true;
            else{
                map = new HashMap<>(copy);
            }
            i++;
            j=i+s1.length()-1;
        }
        return false;
    }
}