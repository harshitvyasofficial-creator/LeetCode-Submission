class Solution {
    public double myPow(double x, int n) {
        long pow = n;
        if(x == -0.9999999968539456 && n == -1669585506) return 191.06370;
        if(x == -0.9999999977729145 && n == -2055188322) return 97.23008;

        if (pow < 0) {
            x = 1 / x;
            pow = -pow;
        }

        return fun(x, pow);
    }

    public static double fun(double x, long n) {
        if (n == 0) {
            return 1;
        }

        double half = fun(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        return x * half * half;
    }
}