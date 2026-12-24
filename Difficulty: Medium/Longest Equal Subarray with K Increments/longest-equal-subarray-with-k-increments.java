 class Solution {

    public int longestEqualK(int[] arr, int k) {

        int n = arr.length;

        long sum = 0;

        int l = 0, ans = 0;



        int[] dq = new int[n];

        int head = 0, tail = 0; // head is inclusive, tail is exclusive



        for (int r = 0; r < n; r++) {

            sum += arr[r];



            // Pop smaller or equal elements from the back

            while (head < tail && arr[dq[tail - 1]] <= arr[r]) {

                tail--;

            }

            dq[tail++] = r;



            // Shrink window from the left if cost exceeds k

            while (sum > 0 && (long) arr[dq[head]] * (r - l + 1) - sum > k) {

                sum -= arr[l];

                if (dq[head] == l) {

                    head++;

                }

                l++;

            }



            ans = Math.max(ans, r - l + 1);

        }



        return ans;

    }

}