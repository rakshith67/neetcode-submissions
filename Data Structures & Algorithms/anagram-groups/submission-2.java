class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap<>();
        for(int i = 0; i < strs.length; i++) {
            int[] count = new int[26];
            String current = strs[i];
            for (int j = 0; j < current.length(); j++) {
                count[current.charAt(j) - 'a']++;
            }
            String key = Arrays.toString(count);
            result.putIfAbsent(key, new ArrayList<>());
            result.get(key).add(current);
        }
        return new ArrayList<>(result.values());
    }
}
