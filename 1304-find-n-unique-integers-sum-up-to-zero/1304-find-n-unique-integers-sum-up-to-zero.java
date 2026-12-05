class Solution {
    public int[] sumZero(int n) {
        int[] ans = new int[n];
        int a = 0;

        for (int i = 1; i <= n / 2; i++) {
            ans[a++] = -i;
            ans[a++] = i;
        }

        if (n % 2 == 1) {
            ans[a] = 0;
        }

        return ans;
    }
}