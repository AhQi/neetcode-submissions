class Solution {
    public int validSubarrays(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();

        int ans = 0;
        int[] nextSmaller = new int[nums.length];
        int n = nums.length;

        for (int i = n - 1; i >= 0; i-- ) {
            while(!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }

            if (stack.size() == 0) {
                nextSmaller[i] = n;
            } else {
                nextSmaller[i] = stack.peek();
            }

            stack.push(i);
        }

        for (int i = 0; i < n; i++) {
            ans += nextSmaller[i] - i;
        }
        return ans;
    }
}
