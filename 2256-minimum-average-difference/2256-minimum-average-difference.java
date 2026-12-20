class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        int ind = 0;
        long res1 = 0;
        long res2 = 0;

        for (int i = 0; i < nums.length; i++) {
            res2 += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            res1 += nums[i];
            res2 -= nums[i];

            long avg1 = res1 / (i + 1);
            long avg2 = 0;

            if (i != nums.length - 1) {
                avg2 = res2 / (nums.length - (i + 1));
            }

            long result = Math.abs(avg1 - avg2);

            if (result < min) {
                min = result;
                ind = i;
            }
        }

        return ind;
    }
}