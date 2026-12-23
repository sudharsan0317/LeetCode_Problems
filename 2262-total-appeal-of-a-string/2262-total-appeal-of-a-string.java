
class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            sum += i - last[ch];
            ans += sum;

            last[ch] = i;
        }

        return ans;
    }
}
