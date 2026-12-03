class Solution {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }

        int left = 1;
        int right = x / 2;
        int ans = 0;
        while(left < right) {
            int mid = left + ((right - left) / 2);
            System.out.println(mid);
            long sqr = (long) mid * mid;
            if (sqr == x) {
                ans = mid;
                left = right;
            }
            else if (sqr < x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}