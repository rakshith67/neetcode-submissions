class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            countMap.put(nums[i], countMap.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] frequency = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry: countMap.entrySet()) {
            int key = entry.getKey();
            int count = entry.getValue();
            if (frequency[count] == null) {
                frequency[count] = new ArrayList<>();
            }
            frequency[count].add(key);
        }

        int[] result = new int[k];
        k--;
        for (int i = nums.length; i > 0 && k >= 0; i--) {
            if (frequency[i] == null) {
                continue;
            }
            int index = 0;
            while (k >= 0 && index < frequency[i].size()) {
                result[k--] = frequency[i].get(index++);
            }
        }
        return result;
    }
}
