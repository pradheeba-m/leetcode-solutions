class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> h = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (h.containsKey(target - nums[i])) {
                int j = h.get(target - nums[i]);
                return new int[] { i, j };
            }
            h.put(nums[i], i);
        }
        return new int[] { -1, -1 };
    }
}