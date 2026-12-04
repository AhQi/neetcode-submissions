class Solution {
    public int[] findMaximums(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();

        int[] answer = new int[nums.length];
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int n = nums.length;

        // find the smaller value on left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                left[i] = -1;
            } else {
                left[i] = stack.peek();
            }

            stack.push(i);
        }
        //System.out.println(Arrays.toString(left));
        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                right[i] = n;
            } else {
                right[i] = stack.peek();
            }

            stack.push(i);
        }
        //System.out.println(Arrays.toString(right));

        for (int i = 0; i < n; i++) {
            int len = right[i] - left[i] - 1;
            answer[len-1] = Math.max(answer[len-1], nums[i]);
        }
        for (int i = n - 2; i >= 0; i--) {
            answer[i] = Math.max(answer[i], answer[i+1]);
        }

        return answer;
    }
}
