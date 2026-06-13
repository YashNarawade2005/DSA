class Solution {
    public int pivotIndex(int[] nums) {
        int lsum, rsum;
        for (int i = 0; i < nums.length; i++) {
            lsum = 0;
            rsum = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums.length == 1)
                    return i;

                if (j < i) {
                    lsum += nums[j];
                }
            }

            for (int k = i + 1; k < nums.length; k++) {
                rsum += nums[k];
            }

            if (lsum == rsum) {
                return i;
            } 

        }

        return -1;
    }
}
