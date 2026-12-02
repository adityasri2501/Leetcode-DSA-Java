class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L; // Guaranteed upper bound: 2 * 10^9

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ca = lcm(c, a);
        long abc = lcm(ab, c);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = countUgly(mid, a, b, c, ab, bc, ca, abc);

            if (count < n) {
                low = mid + 1;
            } else {
                // Keep mid as a candidate since count >= n
                high = mid;
            }
        }

        return (int) low;
    }

    private long countUgly(long num, long a, long b, long c,
                           long ab, long bc, long ca, long abc) {
        return (num / a) + (num / b) + (num / c)
             - (num / ab) - (num / bc) - (num / ca)
             + (num / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}