class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int[] result = new int[k];
        for (int j = 0; j < k; j++) {
            int maxcount = 0;
            int bestnum = 0;
            for (int key : map.keySet()) {
                if (map.get(key) > maxcount) {
                    maxcount = map.get(key);
                    bestnum = key;
                }
            }
            result[j] = bestnum;
            map.remove(bestnum);
        }
        return result;
    }
}