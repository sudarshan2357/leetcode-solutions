class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n], right = new int[n];  // the non-decreasing run that ends at i, that starts at i
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int i = 1; i < n; i++)
            if (nums[i - 1] <= nums[i])
                left[i] = left[i - 1] + 1;
        for (int i = n - 2; i >= 0; i--)
            if (nums[i] <= nums[i + 1])
                right[i] = right[i + 1] + 1;


        int ans = Math.min(Arrays.stream(left).max().getAsInt() + 1, n);  // a whole run and one replaced neighbour
        for (int i = 1; i < n - 1; i++)
            if (nums[i - 1] <= nums[i + 1])  // nums[i] replaced: two runs glued together
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);

        return ans;
    }
}


// Replacement is a Joker
// A run breaks where a number drops: that's the cut. The replaced element can become any number, so it is a joker that stitches the cut: it fits anywhere, as long as its two neighbours agree with each other.

// Look at the replaced element from both sides
// Say we replace nums[i]. On its left there is a non-decreasing run that ends at i - 1, on its right a run that starts at i + 1. The joker can stand between them only if the left run ends not higher than the right run starts:

// 1 2 [9] 3 4        2 <= 3, so 9 can become 2 or 3
// left run: 2   right run: 2   →   2 + 1 + 2 = 5
// if nums[i - 1] <= nums[i + 1]:  # nums[i] replaced: two runs glued together
//     ans = max(ans, left[i - 1] + 1 + right[i + 1])
// If the two sides don't agree
// Then the joker can still join one of them. So any run can grow by one element, and the best choice is the longest run. Only when that run is the whole array there is nothing to add.

// 1 2 3 [1] 2        3 <= 2 is false, no gluing
// the run 1 2 3 takes the next element as a joker   →   3 + 1 = 4
// ans = min(max(left) + 1, n)  # a whole run and one replaced neighbour