class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for (int x : nums) {
            sum += x;
        }
        long s = 0;
        long dif = Long.MAX_VALUE;
        int ind = 0;
        for (int i = 0; i < n; i++) {
            s += nums[i];
            sum -= nums[i];
            long leftAvg = s / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : sum / (n - i - 1);
            long d = Math.abs(leftAvg - rightAvg);
            if (d < dif) {
                dif = d;
                ind = i;
            }
        }
        return ind;
    }
}
