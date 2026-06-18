class Solution {
    public int[] plusOne(int[] digits) {

        int arr[] = new int[digits.length + 1];
        int carry = 0;
       System.arraycopy(digits, 0, arr, 0, digits.length);

        for (int i = digits.length - 1; i >= 0; i--) {
          

            if (arr[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i]=0;

        }
              int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;

    }
}
