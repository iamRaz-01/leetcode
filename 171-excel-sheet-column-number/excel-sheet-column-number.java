class Solution {
    public int titleToNumber(String columnTitle) {
        int row = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            int val = columnTitle.charAt(i) - 'A' + 1;
            row = row * 26 + val;
        }
        return row;
    }
}