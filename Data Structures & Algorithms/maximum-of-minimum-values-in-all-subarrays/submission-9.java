class Solution {
    public int[] findMaximums(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Nearest strictly smaller element to the left
        for (int i = 0; i < n; i++) {
            while(!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
            
        }

        stack.clear();

        // 2. Nearest strictly smaller element to the right
        for (int i = n - 1; i >= 0; i--) {
            while(!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? nums.length : stack.peek();
            stack.push(i);
        }

        // 3. Record max minimum for each element's maximum valid window length
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            //System.out.println(i +":"+right[i]+":"+left[i]);
            int width = right[i]-left[i]-1;
            ans[width-1] = Math.max(ans[width-1], nums[i]);
        }


        // 4. Propagate maximums right-to-left for shorter subarray lengths
        for (int i = n - 2; i >= 0; i--) {
    ans[i] = Math.max(ans[i], ans[i + 1]);
}

        return ans;
    }
}