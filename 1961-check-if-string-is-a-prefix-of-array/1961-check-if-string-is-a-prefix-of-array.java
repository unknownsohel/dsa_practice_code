class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0; 
        int j = 0;
        int k = 0;
        while (i < words.length && k < s.length()) {
            if (j == words[i].length()) {
                j = 0;
                i++;
            } else if (words[i].charAt(j) == s.charAt(k)) {
                j++;
                k++;
            } else {
                return false;
            }
        }
        return k == s.length() && (i == words.length || j == words[i].length());
    }
}