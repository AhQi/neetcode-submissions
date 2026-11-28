class Solution {
    public int trap(int[] height) {
        int[] left = new int[height.length];
        int[] right = new int[height.length];

        int prev = -1;
        for (int i = 0; i < height.length; i++) {
            left[i] = prev;

            if (i == 0 || prev != -1 && height[i] > prev) {
                prev =  height[i];
            } 
        }

        prev = -1;
        for (int i = height.length - 1; i >= 0 ; i--) {
            right[i] = prev;

            if (i == height.length - 1 || prev != -1 && height[i] > prev) {
                prev =  height[i];
            } 
        }

        int rain = 0;
        for (int i = 1; i < height.length - 1; i++) {
            if (height[i] < left[i] && height[i] < right[i]) {
                rain += Math.min(left[i], right[i]) - height[i];
            }
        }

        return rain;
    }
}
