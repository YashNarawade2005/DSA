class Solution {
    public int[] leftRightDifference(int[] nums) {

        int answer[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int lsum = 0;
            int rsum = 0;

            if (i == 0)
                lsum = 0;
            for (int k = 0; k < i; k++) {
                lsum += nums[k];
            }

            for (int j = i + 1; j < nums.length; j++) {
                rsum += nums[j];
            }

            if (lsum < rsum) {
                answer[i] = (rsum - lsum);
            } else {
                answer[i] = (lsum - rsum);
            }

        }
        return answer;

    }
}
