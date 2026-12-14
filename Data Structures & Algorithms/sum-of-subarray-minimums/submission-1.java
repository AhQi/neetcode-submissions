class Solution {
    public int sumSubarrayMins(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();

        int ans = 0;
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        int n = arr.length;

        // find the smaller value on left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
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
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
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
        int MOD = 1000000007;   
        for (int i = 0; i < n; i++) {
            int start = i - left[i];
            int end = right[i] - i;
            ans = (ans + arr[i] * start * end )% MOD;
        }


        return ans;
    }
}
