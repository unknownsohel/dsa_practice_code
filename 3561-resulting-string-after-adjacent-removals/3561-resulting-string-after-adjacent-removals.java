class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            if (top >= 0) {
                int diff = Math.abs(stack[top] - c);

                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }

            stack[++top] = c;
        }

        return new String(stack, 0, top + 1);
    }
}