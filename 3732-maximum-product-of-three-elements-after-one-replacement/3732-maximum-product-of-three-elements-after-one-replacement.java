class Solution {

    public long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx) {
                mx2 = mx;
                mx = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }
        return mx * mx2 * 100000L;
    }
}

// Time complexity: O(n).

// We only need to traverse the array once.

// Space complexity: O(1).

// We only need a constant number of additional variables.