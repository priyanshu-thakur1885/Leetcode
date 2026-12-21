class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> m = new HashMap<>();

        for(int a : arr){
            m.put(a, m.getOrDefault(a, 0)+1);
        }

        HashSet<Integer> mp = new HashSet<>();

        for(int freq : m.values()){
            if(mp.contains(freq)){
                return false;
            }
            mp.add(freq);
        }
        return true;
    }
}