class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> ends = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--)
            ends.put(operations[i][0], ends.getOrDefault(operations[i][1], operations[i][1]));
        for (int i = 0; i < nums.length; i++)
            nums[i] = ends.getOrDefault(nums[i], nums[i]);
        return nums;
    }
}


// Time Complexity : O(n + m) 
// Space Complexity : O(m)
/* ----- Approach --------
A replaced number stays at its place, only its value changes. So positions don't matter: for every number of nums we only need to know what it finally becomes.

An operation old → new says: from this moment old lives on as new. So old ends as whatever new ends as.

What do we need to use that?
The end of new. It is decided only by the operations that come after this one.

So read those first.
Go through the operations from the last to the first. When we reach old → new, the end of new is already known, or nothing replaces it later and it stays new. */