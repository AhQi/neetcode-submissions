class Solution {
    public int minNumberOperations(int[] target) {
        return helper(target, 0, target.length - 1, 0);
    }

    private int helper(int[] target, int l, int r, int h) {
        if (l > r) {
            return 0;
        }

        int minIdx = l;

        for (int i = l+1; i <= r; i++) {
            if (target[minIdx] > target[i]) {
                minIdx = i;
            }
        }

        int res = target[minIdx] - h;

        res += helper(target, l, minIdx - 1, target[minIdx]);
        res += helper(target, minIdx + 1, r, target[minIdx]);
        return res;
    }
}