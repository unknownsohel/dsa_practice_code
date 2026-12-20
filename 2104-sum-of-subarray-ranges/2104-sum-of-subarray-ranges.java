class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        int l=0;
        int s=0;
        for(int i=0;i<nums.length;i++){
            int large =Integer.MIN_VALUE;
            int small= Integer.MAX_VALUE;
            for(int j=i;j<nums.length;j++){
                large =Math.max(large,nums[j]);
                small = Math.min(small,nums[j]);
                sum+= large-small;
            }
        }
        return sum;
    }
}