/*
* PROMPT:
* You are given a 9x9 Sudoku board board. A Sudoku board is valid if
* following rules are followed:
*
* 1. Each row contains digits 1-9 without dupes
* 2. Each column contains digits 1-9 without dupes
* 3. Each of the nine 3x3 sub-boxes in the grid contain digits 1-9 without dupes
*
* Return true if Sudoku board is valid, false otherwise
*
* CONSTRAINTS:
* board.length == 9
* board[i].length == 9
* board[i][j] is a digit 1-9 or '.'
*
* ALGORITHM:
* 1. Create an array of HashSets for each row, column, and box
*    -since there are 9 of each, they should hold 9 indices
*    -the HashSets should hold characters
*
* 2. Fill the arrays with HashSets
*
* 3. Traverse through every row and column inside the board:
*    -if the current cell is a '.', skip it
*    -calculate which box you're at: (row/3) x 3 + (col/3)
*    -if the HashSet corresponding to current row, col, and box
      already contain the number you're trying to insert, they
      are INVALID -> return false
*    -otherwise, add the current number to HashSets corresponding
      to each row, col, and box
*
* 4. No dupes encountered, return true
*/
class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Create HashSet arrays for each row, col, and box
        Set<Character>[] rows = new Set[9];
        Set<Character>[] cols = new Set[9];
        Set<Character>[] boxes = new Set[9];

        // Populate each array with Sets
        for(int i = 0; i < board.length; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        // Traverse through each row, column, and box inside the board
        for(int r = 0; r < board.length; r++) {
            for(int c = 0; c < board[0].length; c++) {
                // Get the char at current cell
                char ch = board[r][c];

                // If we land on empty space, skip it
                if(ch == '.') continue;

                // Calculate which box we're currently at
                int boxIdx = (r / 3) * 3 + (c / 3);

                // Check validity across each row, col, and box
                if((rows[r].contains(ch)) || 
                    (cols[c].contains(ch)) ||
                    (boxes[boxIdx].contains(ch))) return false;

                // If we don't already have the character, add it to each
                rows[r].add(ch);
                cols[c].add(ch);
                boxes[boxIdx].add(ch);
            }
        }

        // No dupes found, return true
        return true;
    }
}
