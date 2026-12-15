class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length, cols = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 1) {  // the top left corner of a new field
                    int r2 = r, c2 = c;
                    for (; r2 < rows && land[r2][c] == 1; r2++) {
                        for (c2 = c; c2 < cols && land[r2][c2] == 1; c2++) {
                            land[r2][c2] = 0;
                        }
                    }
                    ans.add(new int[] {r, c, r2 - 1, c2 - 1});
                }
            }
        }
        return ans.toArray(new int[0][]);
    }
}

// Approach: Find a Corner, Erase the Field
// Every field is a rectangle, so we don't need DFS or BFS. We only need its two corners.

// The first farmland cell we meet is a top left corner
// We go through the grid row by row, from left to right. Everything above and to the left of the current cell was already visited. So if we meet farmland, it can't have farmland of its own field above it or on its left: it is the top left corner.

// if land[r][c]:  # the top left corner of a new field
// Walk down and right, and erase
// From the corner we go down the first column of the field, and in every row we go right while it is farmland. Every cell we step on turns into forest. Where the walk stops is one step past the bottom right corner.

// r2 = r
// while r2 < rows and land[r2][c]:
//     c2 = c
//     while c2 < cols and land[r2][c2]:
//         land[r2][c2] = 0
//         c2 += 1
//     r2 += 1
// ans.append([r, c, r2 - 1, c2 - 1])
// Why erase
// After that the field is gone, so the scan never meets it again, and the next farmland cell is the corner of a new field.

// 1 1 0 1        . . 0 1        . . 0 .
// 1 1 0 0   →    . . 0 0   →    . . 0 0   →   ...
// 0 0 1 1        0 0 1 1        0 0 1 1
// Complexity
// O(mn) Time and O(1) Space: the scan visits every cell once, and every cell is erased at most once