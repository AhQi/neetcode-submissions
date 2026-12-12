class Solution {
    public int maxWidthRamp(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        int answer = 0;
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (stack.isEmpty() || nums[stack.peek()] > nums[i]) {
                stack.push(i);
            }
        }

        for (int i = n-1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                int index = stack.pop();
                answer = Math.max(answer, i - index);
            }
        }
        
        return answer;
    }
}
