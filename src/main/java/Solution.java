class Solution {
    public int totalWaviness(int num1, int num2) {
        int res = 0;
        for (int i = num1; i <= num2; i++) {
            res += check(i);
        }

        return res;
    }

    int check(int x) {
        int c = 0;
        String s = String.valueOf(x);
        for (int i = 1; i < s.length() - 1; i++) {
            if (s.charAt(i - 1) < s.charAt(i) && s.charAt(i + 1) < s.charAt(i)) {
                c++;
            }
            if (s.charAt(i - 1) > s.charAt(i) && s.charAt(i + 1) > s.charAt(i)) {
                c++;
            }
        }
        return c;
    }
}