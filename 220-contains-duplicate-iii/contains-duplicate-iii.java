
class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeMap<Long, Integer> map = new TreeMap<>();
        int i = 0;
        for (int j = 0; j < nums.length; j++) {
            long curr = nums[j];
            // Find the smallest key >= curr - valueDiff
            Long key = map.ceilingKey(curr - valueDiff);
            // Check whether it is also <= curr + valueDiff
            if (key != null && key <= curr + valueDiff) {
                return true;
            }
            map.put(curr, map.getOrDefault(curr, 0) + 1);
            // Maintain window size <= indexDiff
            if (j - i >= indexDiff) {
                long remove = nums[i];
                map.put(remove, map.get(remove) - 1);
                if (map.get(remove) == 0) {
                    map.remove(remove);
                }
                i++;
            }
        }

        return false;
    }
}
