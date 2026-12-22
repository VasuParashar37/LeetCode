class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer>map=new HashMap<>();
        char[]chr=s.toCharArray();
        for(char ch:chr)
            map.put(ch, map.getOrDefault(ch,0)+1);
        if(map.size()<=k)return 0;
        List<Integer>list=new ArrayList<>(map.values());
        int toRemove = map.size()-k;
        Collections.sort(list);
        int count=0;
        for(int i=0;i<toRemove;i++){
            count=count+list.get(i);
        }
        return count;
    }
}