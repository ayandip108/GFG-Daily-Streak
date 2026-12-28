class Solution {

    public static int[] findNGE(int[] nums) {

        int n = nums.length;
        int[] next = new int[n];

        Stack<Integer> stk = new Stack <> ();
        for(int i=n-1; i>=0; i--) {
            while(!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }

            next[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
        }

        return next;
    }

    public static int[] findNSE(int[] nums) {

        int n = nums.length;
        int[] next = new int[n];

        Stack<Integer> stk = new Stack <> ();
        for(int i=n-1; i>=0; i--) {
            while(!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }

            next[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
        }

        return next;
    }

    public static int[] findPGE(int[] nums) {

        int n = nums.length;
        int[] prev = new int[n];

        Stack<Integer> stk = new Stack <> ();
        for(int i=0; i<n; i++) {

            while(!stk.isEmpty() && nums[stk.peek()] < nums[i]) {
                stk.pop();
            }

            prev[i] = stk.isEmpty() ? -1 : stk.peek();
            stk.push(i);
        }

        return prev;
    }

    public static int[] findPSE(int[] nums) {

        int n = nums.length;
        int[] prev = new int[n];

        Stack<Integer> stk = new Stack <> ();
        for(int i=0; i<n; i++) {

            while(!stk.isEmpty() && nums[stk.peek()] > nums[i]) {
                stk.pop();
            }

            prev[i] = stk.isEmpty() ? -1 :stk.peek();
            stk.push(i);
        }

        return prev;
    }

    public static long sumOfMinSubarray(int[] nums) {

        int n = nums.length;

        int[] nse = findNSE(nums);
        int[] pse = findPSE(nums);

        long sum = 0;

        for(int i=0; i<n; i++) {
            sum += (i - pse[i]) * (nse[i] - i) * nums[i];
        }

        return sum;
    }

    public static long sumOfMaxSubarray(int[] nums) {

        int n = nums.length;

        int[] nge = findNGE(nums);
        int[] pge = findPGE(nums);

        long sum = 0;

        for(int i=0; i<n; i++) {
            sum += (i - pge[i]) * (nge[i] - i) * nums[i];
        }

        return sum;
    }

    public int subarrayRanges(int[] nums) {
        // code here

        int n = nums.length;

        return (int) (sumOfMaxSubarray(nums) - sumOfMinSubarray(nums));
    }
}