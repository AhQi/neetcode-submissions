class Solution {
    public int lengthOfLongestSubstring(String s) {
       Map<Character, Integer> lastSeen = new HashMap<>();
       int left = 0;
       int ans = 0;

       for (int right = 0; right < s.length(); right++) {
            Character c = s.charAt(right);

            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left ) {
                left = lastSeen.get(c) + 1;
            }
            ans = Math.max(ans, right - left + 1);
            lastSeen.put(c, right);
       }

       return ans;
    }
}
