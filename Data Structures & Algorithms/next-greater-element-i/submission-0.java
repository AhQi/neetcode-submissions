class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[nums1.length];

        for (int i = nums2.length - 1; i >= 0; i--) {
            if (i == nums2.length - 1) {
                map.put(nums2[i], -1);
                continue;
            }

            int prev = nums2[i+1];
            while(prev < nums2[i]) {
                if (prev == -1) {
                    break;
                }
                prev = map.get(prev);
            }
            map.put(nums2[i], prev);
        }

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}