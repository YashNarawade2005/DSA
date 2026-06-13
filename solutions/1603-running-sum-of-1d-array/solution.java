class Solution {
    public int[] runningSum(int[] nums) {
        int fibo = 0;
        int result[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            fibo += nums[i];

            result[i] = fibo;
        }
        return result;
    }
}
