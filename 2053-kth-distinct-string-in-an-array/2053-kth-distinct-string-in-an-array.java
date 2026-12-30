class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicate = new HashSet<>();
        for (String s : arr) {
            if (!seen.add(s)) {
                duplicate.add(s);
            }
        }
        int count = 0;
        for (String s : arr) {
            if (!duplicate.contains(s)) {
                count++;
                if (count == k) {
                    return s;
                }
            }
        }
        return "";
    }
}