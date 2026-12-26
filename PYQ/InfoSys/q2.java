package PYQ.InfoSys;

import java.util.*;
// Example 1
// From your image, Example 1 is:
// N = 3

// M = 3

// 1 9 2
// 9 9 3
// 9 9 4


// Output:
// 5

// Let's understand it carefully.
// Grid:
//         column
//         0  1  2

// row 0   1  9  2
// row 1   9  9  3
// row 2   9  9  4

// We can start at:
// (0,0) = 1

// Step 1: Start at 1
// 1

// Current value:
// 1

// The cell immediately to the right is:
// 9

// Normally we could go:
// 1 → 9

// But that doesn't lead to the longest path.
// Instead, we use our Dash.
// Step 2: Dash from 1 to 2
// We have:
// 1   9   2
// ↑       ↑
// start   destination

// The Dash jumps over 9.
// So:
// 1 ─────→ 2

// The intermediate 9 is ignored.
// Therefore the path currently contains:
// 1, 2

// Length:
// 2

// And our Dash is now used.
// Step 3: 2 → 3
// From 2, we can move down:
// 2
// ↓
// 3

// because:
// 3 > 2

// Path:
// 1 → 2 → 3

// Length:
// 3

// Step 4: 3 → 4
// Move down again:
// 3
// ↓
// 4

// because:
// 4 > 3

// Path:
// 1 → 2 → 3 → 4

// Length:
// 4

// Step 5: 4 → 9
// From 4, move left:
// 9 ← 4

// Since:
// 9 > 4

// this is valid.
// So:
// 1 → 2 → 3 → 4 → 9

// Length:
// 5

// Therefore:
// Answer = 5

// The important observation
// The Dash allowed us to bypass the 9:
// 1 → [9] → 2

// Without the Dash, reaching 2 from 1 would be impossible because:
// 9 > 1

// but then:
// 2 < 9



// We will define:
// dfs(row, col, used)

// Meaning:
// Starting from (row, col), what is the maximum number of cells I can visit from here?

// where:
// used = 0 → Dash is still available
// used = 1 → Dash has already been used

// So we have only:
// N × M × 2

// states.
// For the maximum constraint:
// 200 × 200 × 2 = 80,000 states

// That's completely manageable.

// 2. The Most Important Part: What Does dfs() Return?
// Suppose we have:
// 10 → 15 → 20

// and we call:
// dfs(0, 0, 0)

// at 10.
// The function returns:
// 3

// because starting from 10, we can visit:
// 10
// 15
// 20

// So:
// dfs(r, c, used)

// 7. Why Do We Need 3 Dimensions?
// Suppose we are at:
// 15

// There are two possibilities.
// Case 1
// We reached 15 without using Dash.
// 10 → 15

// We can still use Dash later.
// Case 2
// We reached 15 after using Dash.
// 10 ──Dash──→ 15

// We cannot use Dash anymore.
// Therefore, these are different situations.
// That's why:
// (row, column)

// is not enough.
// We need:
// (row, column, Dash status)

// Hence:
// memo[r][c][used]

// Direction Arrays
// static int[] dr = {-1, 1, 0, 0};
// static int[] dc = {0, 0, -1, 1};

// These represent four directions.
// k	dr[k]	dc[k]	Direction
// 0	  -1	 0	         Up
// 1	  1	     0          	Down
// 2	  0	     -1	         Left
// 3	  0	     1	         Right


// So:
// int nr = r + dr[k];
// int nc = c + dc[k];

// calculates the neighboring cell.

// 28. Why Do We Call DFS From Every Cell?
// At the end:
// for (int i = 0; i < n; i++) {
//     for (int j = 0; j < m; j++) {

//         answer = Math.max(
//             answer,
//             dfs(i, j, 0)
//         );
//     }
// }

// Why every cell?
// Because the problem doesn't tell us where the path must start.
// The path can start anywhere.
// For example:
// 9  10
// 2   3

// Maybe the best path starts at 2.
// But in another grid, the best path could start somewhere else.
// So we calculate:
// dfs(0,0,0)
// dfs(0,1,0)
// dfs(1,0,0)
// dfs(1,1,0)
// ...

// and take the maximum.
public class q2 {

    static int n;
    static int m;

    static int[][] grid;

    // memo[row][col][used]
    static int[][][] memo;

    // Four normal directions:
    // Up, Down, Left, Right
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};


    static int dfs(int r, int c, int used) {

        // If we have already calculated this state,
        // return the stored answer.
        if (memo[r][c][used] != 0) {
            return memo[r][c][used];
        }

        // At minimum, we can visit the current cell itself.
        int best = 1;


        // ------------------------------------------------
        // 1. Try normal moves
        // ------------------------------------------------

        for (int k = 0; k < 4; k++) {

            int nr = r + dr[k];
            int nc = c + dc[k];

            // Check whether the new cell is inside the grid.
            if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                continue;
            }

            // We can move normally only if the
            // next cell has a strictly greater value.
            if (grid[nr][nc] > grid[r][c]) {

                int pathLength = 1 + dfs(nr, nc, used);

                best = Math.max(best, pathLength);
            }
        }


        // ------------------------------------------------
        // 2. Try Dash move
        // ------------------------------------------------

        // Dash can be used only if it has not been used yet.
        if (used == 0) {

            for (int k = 0; k < 4; k++) {

                // Dash moves TWO cells in the same direction.
                int nr = r + 2 * dr[k];
                int nc = c + 2 * dc[k];

                // Check whether the destination is inside
                // the grid.
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }

                // Destination must have a strictly greater value.
                if (grid[nr][nc] > grid[r][c]) {

                    // We use Dash now, so the next state
                    // has used = 1.
                    int pathLength = 1 + dfs(nr, nc, 1);

                    best = Math.max(best, pathLength);
                }
            }
        }


        // Store the answer for this state.
        memo[r][c][used] = best;

        return best;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        grid = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // Create memoization table.
        memo = new int[n][m][2];

      

        int answer = 1;

        // The path can start from ANY cell.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                answer = Math.max(
                    answer,
                    dfs(i, j, 0)
                );
            }
        }

        System.out.println(answer);

        sc.close();
    }
}