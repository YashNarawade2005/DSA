class Solution {
    public String rearrangeString(String s, char x, char y) {

        StringBuilder yChars = new StringBuilder();
        StringBuilder others = new StringBuilder();
        StringBuilder xChars = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == y) {
                yChars.append(ch);
            } else if (ch == x) {
                xChars.append(ch);
            } else {
                others.append(ch);
            }
        }

        return yChars.append(others).append(xChars).toString();
    }
}
