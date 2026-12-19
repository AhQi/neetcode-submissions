class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int maxLen = 0;

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            if (set.contains(num-1)) {
                continue;
            }

            int len = 1;
            while (set.contains(num+1)) {
                len++;
                num++;
            }

            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }
}
