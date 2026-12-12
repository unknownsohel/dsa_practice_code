class Solution {
    public long maxProduct(int[] nums) {
        long x = 0, y = 0;
        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val > x) {
                y = x;
                x = val;
            } else if (val > y) {
                y = val;
            }
        }
        return x * y * 100000;
    }
}