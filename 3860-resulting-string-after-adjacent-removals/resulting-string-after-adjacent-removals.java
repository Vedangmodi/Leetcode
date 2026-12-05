class Solution {
    public String resultingString(String s) {
        char[] a = s.toCharArray();
        int k = 0;
        for (char c : a) {
            if (k > 0 && (Math.abs(a[k - 1] - c) == 1 || Math.abs(a[k - 1] - c) == 25))
                k--;
            else
                a[k++] = c;
        }
        return new String(a, 0, k);
    }
}