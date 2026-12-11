class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        int[] left = new int[n + 1];
        int[] right = new int[n + 1];
        left[0] = -1;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) left[i + 1] = m;
            else {
                left[i + 1] = j;
                j++;
            }
        }
        right[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) right[i] = -1;
            else {
                right[i] = j;
                j--;
            }
        }
        if (left[n] < m) return true;
        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1] - 1) return true;
        }
        return false;
    }
}


// Approach
// We use two arrays, left and right, to find the earliest and latest possible matching positions in t.

// If s is longer than t, return false because it cannot be a subsequence.

// Build the left array: Traverse s from left to right and find the earliest matching positions in t. left[i] stores the position where the first i characters of s can end.

// Build the right array: Traverse s from right to left and find the latest matching positions in t. right[i] stores the position where the suffix starting at index i can begin.

// If left[n] < m, the entire string is already a subsequence, so return true.

// Otherwise, try each index i as the position where we use our one allowed change. Check whether there is an unused position between left[i] and right[i + 1]:
// left[i] < right[i + 1] - 1

// If this condition is true for any index, return true. Otherwise, return false.

// Complexity
// Time Complexity: O(n + m) where n is the length of s and m is the length of t. Each of the two pointer sweeps examines every character of t at most once.

// Space Complexity: O(n) for the two arrays left and right. No other extra memory is needed beyond a few integer variables.