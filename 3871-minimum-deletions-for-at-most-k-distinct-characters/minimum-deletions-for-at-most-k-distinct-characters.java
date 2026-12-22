class Solution {
    public int minDeletion(String s, int k) {
       Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        if (freqMap.size() <= k) {
            return 0;
        }

        List<Integer> frequencies = new ArrayList<>(freqMap.values());
        Collections.sort(frequencies);  

        int deletions = 0;
        int extra = freqMap.size() - k; 

        for (int i = 0; i < extra; i++) {
            deletions += frequencies.get(i); 
        }

        return deletions;
    }
}