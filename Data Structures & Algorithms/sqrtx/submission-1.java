class Solution {
    public int mySqrt(int x) {
        int left = 0;
        int right = x;
        int mid = 0;
        while(left < right) {
            mid = (right / 2) + left;
            int sqr = mid * mid;
            if (sqr ==  x) {
                left = right;
            }
            else if (sqr < x) {
                left = mid + 1;
            } else {
                right = left + mid-1;
            }
        }
        return mid;
    }
}