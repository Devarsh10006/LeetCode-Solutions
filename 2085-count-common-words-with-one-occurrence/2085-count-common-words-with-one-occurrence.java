class Solution {
    public int countWords(String[] words1, String[] words2) {
        
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();

        for (String w : words1) {
            map1.put(w, map1.getOrDefault(w, 0) + 1);
        }

        for (String w : words2) {
            map2.put(w, map2.getOrDefault(w, 0) + 1);
        }

        int ans = 0;
        for (Map.Entry<String, Integer> entry : map1.entrySet()) 
        {
            if (entry.getValue() == 1 && 
                map2.getOrDefault(
                    entry.getKey(), 0) == 1)
            {
                ans++;
            }
        }

        return ans;
    }
}