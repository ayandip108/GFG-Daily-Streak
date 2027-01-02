class Solution {
    int count(int[] arr, int limit) {
            int total = 0;
            int len = 0;

            for (int num : arr) {
                if (num <= limit) {
                    len++;
                    total += len;
                } else {
                    len = 0;
                }
            }

            return total;
        }
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        return count(arr, r) - count(arr, l - 1);
    }
}