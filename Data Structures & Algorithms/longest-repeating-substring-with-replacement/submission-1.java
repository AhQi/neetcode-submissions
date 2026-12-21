class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> charFrequency = new HashMap<>();
        int left = 0;
        int ans = 0, maxf = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            charFrequency.put(c,
                charFrequency.getOrDefault(c, 0) + 1);
            maxf = Math.max(maxf, charFrequency.get(c));
            
            while ((right - left + 1) - maxf > k ) {
                charFrequency.put(s.charAt(left), charFrequency.get(s.charAt(left))-1);
                left++;
            }
            ans = Math.max(ans, right - left + 1);

        }
        return ans;
    }
}
