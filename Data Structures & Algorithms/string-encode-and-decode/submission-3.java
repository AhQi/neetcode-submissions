class Solution {

    public String encode(List<String> strs) {
        String encodedString = "";

        for (String str : strs) {
            encodedString += str.length() + "#" + str;
        }

        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> decodedStrings = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            int separatorIndex = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, separatorIndex));
            String decodedStr = str.substring(separatorIndex+1, separatorIndex+1+length);
            decodedStrings.add(decodedStr);
            i = separatorIndex+1+length;
        }

        return decodedStrings;
    }
}
