class Solution {
    public int pivotIndex(int[] nums) {
        int prefSum[] = new int[nums.length];

        prefSum[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefSum[i] = prefSum[i - 1] + nums[i];
        }

        int totSum = prefSum[nums.length - 1];

        int lsum = 0;
        for (int i = 0; i < nums.length; i++) {

            if (i == 0) {
                if (totSum - nums[i] == lsum) {

                    return i;
                }else{
                    i=1;
                }
            }

            if (prefSum[i - 1] == totSum - prefSum[i - 1] - nums[i]) {
                return i;
            }
        }
        return -1;
    }
}
