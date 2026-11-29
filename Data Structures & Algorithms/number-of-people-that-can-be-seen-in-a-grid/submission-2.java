class Solution {
    public int[][] seePeople(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] ans = new int[m][n];

        // Process each row, looking to the right
        for (int r = 0; r < m; r++) {
            Deque<Integer> stack = new ArrayDeque<>();

            for (int c = n - 1; c >= 0; c--) {
                int h = heights[r][c];

                while (!stack.isEmpty() && stack.peek() < h) {
                    ans[r][c]++;
                    stack.pop();
                }

                if (!stack.isEmpty()) {
                    ans[r][c]++;

                    // Equal height blocks everyone farther away
                    if (stack.peek() == h) {
                        stack.pop();
                    }
                }

                stack.push(h);
            }
        }

        // Process each column, looking downward
        for (int c = 0; c < n; c++) {
            Deque<Integer> stack = new ArrayDeque<>();

            for (int r = m - 1; r >= 0; r--) {
                int h = heights[r][c];

                while (!stack.isEmpty() && stack.peek() < h) {
                    ans[r][c]++;
                    stack.pop();
                }

                if (!stack.isEmpty()) {
                    ans[r][c]++;

                    if (stack.peek() == h) {
                        stack.pop();
                    }
                }

                stack.push(h);
            }
        }

        return ans;
    }
}