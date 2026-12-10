/*
* PROMPT:
* Given 2D grid of characters board and list of strings words, return all
* words in grid
*
* For word to be present it must be possible to form word with path in board
* with horizontally or vertically neighboring cells
*
* CONSTRAINTS:
* 1 <= board.length, board[i].length <= 12
* board[i] consists only of lowercase
* 1 <= words.length <= 30,000
* 1 <= words[i].length <= 10
* words[i] consists only of lowercase English letters
* All strings within words distinct
*
* ALGORITHM:
* 1. Build a Trie:
*    -define inner class TrieNode to store int array (26)
*    -each node stores a word
*    -start current node at root
*    -if we don't already have node for prefix, make one
*    -point current node to the child node
*    -set the word to the input
*
* 2. Search the grid:
*    -after inserting the word, search the grid for matching words
*    -return the resulting list
*
* 3. DFS:
*    -bound check the current row and column
*    -get the current char
*    -see if it has a next -> if so, add it to the list
*    -if the next's word field isn't null, search this branch too
*    -mark the cell visited
*    -search in all 4 directions
*    -restore cell to original state
*/
class Solution {
    // Inner class TrieNode
    private static class TrieNode {
        // Store fixed int array of size 26
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    // Define the root
    private final TrieNode root = new TrieNode();

    // Define list to hold result
    private final List<String> result = new ArrayList<>();

    // Insert into the Trie
    private void insert(String word) {
        // Start at the root
        TrieNode current = root;

        // Process each word char-by-char
        for(char ch : word.toCharArray()) {
            int index = ch - 'a';

            // Check if we already have a branch for character
            if(current.children[index] == null) {
                // If not, make a new one
                current.children[index] = new TrieNode();
            }

            // Point current node to the child node
            current = current.children[index];
        }

        // Mark final node with the word input
        current.word = word;
    }

    // Get all the words in the grid
    public List<String> findWords(char[][] board, String[] words) {
        // Process each word in the list
        for(String word : words) {
            insert(word);
        }

        // Traverse the grid
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[0].length; col++) {
                dfs(board, row, col, root);
            }
        }

        // Return resulting list
        return result;
    }

    // Perform DFS on the grid
    private void dfs(
        char[][] grid,
        int r,
        int c,
        TrieNode node
    ) {
        // Bound check current grid position
        // If out-of-bounds or visited, stop
        if(r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length ||
            grid[r][c] == '#') return;

        // Get current char
        char ch = grid[r][c];

        // See if it has a next
        TrieNode next = node.children[ch - 'a'];

        // If no child is found, stop
        if(next == null) return;

        // If it has a word, add to result
        if(next.word != null) {
            result.add(next.word);

            // Mark word to avoid reusing
            next.word = null;
        }

        // Mark cell visited
        grid[r][c] = '#';

        // DFS in 4 directions
        dfs(grid, r + 1, c, next);
        dfs(grid, r - 1, c, next);
        dfs(grid, r, c + 1, next);
        dfs(grid, r, c - 1, next);

        // Restore cell to original state
        grid[r][c] = ch;
    }
}
