import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

   
            int prev = last[ch - 'a'];

            int left = i - prev;

            int right = n - i;

            ans += (long) left * right;

            last[ch - 'a'] = i;
        }

        return ans;
    }
}