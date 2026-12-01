
class Solution {
    // Find GCD
    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    // Find LCM safely, capped at limit
    public long lcm(long a, long b, long limit) {
        long x = a / gcd(a, b);

        if (x > limit / b) {
            return limit + 1;
        }
        return x * b;
    }
    // Count ugly numbers from 1 to mid
    public long count(long mid, long a, long b, long c,
                      long ab, long bc, long ac, long abc) {

        return mid / a
             + mid / b
             + mid / c
             - mid / ab
             - mid / bc
             - mid / ac
             + mid / abc;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long limit = (long) Math.min(a, Math.min(b, c)) * n;
        // Calculate pairwise LCM
        long ab = lcm(a, b, limit);
        long bc = lcm(b, c, limit);
        long ac = lcm(a, c, limit);

        // Calculate LCM of all three numbers
        long abc = ab > limit
                ? limit + 1
                : lcm(ab, c, limit);

        long low = 1;
        long high = limit;

        // Binary Search
        while (low < high) {

            long mid = low + (high - low) / 2;

            long total = count(mid, a, b, c,
                               ab, bc, ac, abc);

            if (total < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }
}
