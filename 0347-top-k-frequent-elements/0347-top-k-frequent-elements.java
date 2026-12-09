class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer>map=new HashMap<>();
        int[]arr=new int[k];
        for(int i:nums){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed());
        for (int i = 0; i < k && i < list.size(); i++) {
            arr[i]=list.get(i).getKey();
        }
        return arr;
    }
}