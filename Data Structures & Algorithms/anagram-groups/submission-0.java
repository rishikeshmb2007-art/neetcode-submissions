class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         if (strs == null || strs.length == 0) {
            return new java.util.ArrayList<>();
        }
        
        // Use fully qualified names for the Hash Map to bypass missing imports
        java.util.Map<String, java.util.List<String>> map = new java.util.HashMap<>();
        
        for (String s : strs) {
            // 1. Manually count character frequencies without Arrays.sort
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
            }
            
            // 2. Build a distinct string key by appending counts manually
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                sb.append(count[i]);
                sb.append('#'); // Separator ensures unique key parsing
            }
            String key = sb.toString();
            
            // 3. Put the values into the grouping Map
            if (!map.containsKey(key)) {
                map.put(key, new java.util.ArrayList<>());
            }
            map.get(key).add(s);
        }
        
        // 4. Wrap up the list of values into the final structured return format
        return new java.util.ArrayList<>(map.values());
    }
}