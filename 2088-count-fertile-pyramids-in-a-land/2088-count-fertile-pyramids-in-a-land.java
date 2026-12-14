class Solution {
    public int countPyramids(int[][] grid) {
        int[][] flipped = grid.clone();
        Collections.reverse(Arrays.asList(flipped));
        return count(grid) + count(flipped);
    }

    private int count(int[][] G) {
        int n = G[0].length, ans = 0;
        int[] prv = new int[n], cur = new int[n];
        for (int[] row : G) {
            cur[0] = row[0];
            cur[n - 1] = row[n - 1];
            for (int c = 1; c < n - 1; c++) {
                int above = Math.min(prv[c], Math.min(prv[c - 1], prv[c + 1]));
                cur[c] = row[c] * (above + 1);
                ans += row[c] * above;
            }
            int[] tmp = prv;
            prv = cur;
            cur = tmp;
        }
        return ans;
    }
}


// Complexity
// O(mn) Time and O(m+n) Space

// One number per cell
// For every cell ask: how tall is the tallest pyramid with its apex here? A barren cell gets 0, a lonely fertile cell gets 1.

// If the tallest one has height 3, then height 2 fits too, because it sits inside. Height 1 is a single cell and is not a pyramid. So a cell with height h is the apex of h - 1 pyramids, and all we need is the height of every cell.

// How a pyramid is built
// Take a pyramid of height 3 and remove its apex A:

// X X X X X        X X X . .       . X X X .       . . X X X
// . X X X .   =    . X . . .   +   . . X . .   +   . . . X .
// . . A . .
// What is left is three pyramids of height 2, standing on the three cells right above the apex. So the tallest pyramid at a cell is limited by the weakest of these three cells:

// height = 1 + min(upper-left, upper, upper-right)
// above = min(prv[c - 1], prv[c], prv[c + 1])
// cur[c] += above
// ans += above
// Here cur starts as a copy of the row, so a fertile cell already holds 1. And above is exactly h - 1, the number of pyramids with the apex in this cell.

// Example

// grid           heights
// 1 1 1 1 1      1 1 1 1 1
// 1 1 1 1 1      1 2 2 2 1
// 0 1 1 1 0      0 2 3 2 0
// The cells of the second row give 1 + 1 + 1 pyramids, the cells of the third row give 1 + 2 + 1. Together 7.

// Borders
// A cell in the first or the last column has nothing on one side above it, so it can't be an apex of anything taller than 1. The loop skips these two columns.

// The other direction
// Pyramids that point up are the same picture in a mirror. Flip the grid upside down and count again.

// return count(grid) + count(grid[::-1])