class Solution {
    public int reverse(int x) {
        // Use long to catch values that overflow 32-bit integer limits
        long y = solve((long) Math.abs((long) x), 0);
        
        if (y < Integer.MIN_VALUE || y > Integer.MAX_VALUE) {
            return 0;
        }
        
        return x < 0 ? (int) -y : (int) y;
    }

    public long solve(long x, long n) {
        if (x == 0) {
            return n;
        }
        return solve(x / 10, n * 10 + x % 10);
    }
}