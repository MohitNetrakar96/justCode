class Solution {
    public int mySqrt(int x) {
        int lo = 0, hi = 46340; 
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if ((long) mid * mid <= x) lo = mid;
            else hi = mid - 1;
        }
        return lo;
    }
}