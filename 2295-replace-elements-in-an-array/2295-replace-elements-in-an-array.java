class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            int index = map.get(oldValue);
            map.remove(oldValue);
            map.put(newValue, index);
        }
        int[] ans = new int[nums.length];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans[entry.getValue()] = entry.getKey();
        }
        return ans;
    }
}
