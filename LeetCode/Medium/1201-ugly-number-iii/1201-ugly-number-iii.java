class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long l = 1;
        long r = (long) n * Math.min(a, Math.min(b, c));

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        while (l < r) {

            long mid = l + (r - l) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count < n) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return (int) l;
    }

    public long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}