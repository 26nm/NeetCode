/*
* PROMPT:
* Given 2D grid of characters board and list of strings words, return
* words present in grid
*
* For word to be present it must be possible to form word with path in
* board with horizontally or vertically neighboring cells. The same cell
* cannot be reused more than once
*
* CONSTRAINTS:
* 1 <= board.length, board[i].length <= 12
* board[i] consists only of lowercase letter
* 1 <= words.length <= 30,000
* 1 <= words[i].length <= 10
* words[i] consists only of lowercase letter
* All strings within words are distinct
*
* ALGORITHM:
* 1. Insert each word into Trie:
*    -define a class TrieNode to hold fixed int array, size 26
*    -and a String word
*    -start current node at the root
*    -process each word char-by-char
*    -convert to ascii index
*    -if we don't have a node for char yet, make one
*    -point current node to this node
*    -set the word's string to itself
*
* 2. Perform DFS:
*    -bound check the current cell or see if it's visited
*    -get current char
*    -see if it has a next -> if not, return
*    -if the next has a word, add it to the list and dedupe (mark null)
*    -mark cell visited
*    -DFS in 4 directions
*    -mark cell visited
*
* 3. Search the grid:
*    -for each word in the input list insert into Trie
*    -traverse the grid, perform dfs for each word
*    -return resulting list
*/
class Solution {
    // Define a Node class to hold the strings
    private static class TrieNode {
        // Fixed int array of size 26 to hold alphabet
        TrieNode[] children = new TrieNode[26];

        // Each Node should hold a string
        String word;
    }

    // Define the root
    private final TrieNode root = new TrieNode();

    // Define the list to hold result
    private final List<String> result = new ArrayList<>();

    // Insert word into the Trie
    private void insert(String word) {
        // Start from the root
        TrieNode current = root;

        // Process each word, char-by-char
        for(char ch : word.toCharArray()) {
            // Convert each char to ASCII value
            int index = ch - 'a';

            // Check if we have a node for this char already
            if(current.children[index] == null) {
                // If not, make a new TrieNode for it
                current.children[index] = new TrieNode();
            }

            // Point current node to this char's node
            current = current.children[index];
        }

        // Set the node's word to the input
        current.word = word;
    }

    // Perform DFS on the grid
    private void dfs(
        char[][] grid,
        int r,
        int c,
        TrieNode node
    ) {
        // Bound check current grid position or check if cell visited
        if(r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length ||
            // If out-of-bounds or visited, stop
            grid[r][c] == '#') return;

        // Get current char
        char ch = grid[r][c];

        // Check if there's another character
        TrieNode next = node.children[ch - 'a'];

        // If no children, stop
        if(next == null) return;

        // If not null, add word to the list and mark used
        if(next.word != null) {
            result.add(next.word);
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

    // Find and return all strings present in the board
    public List<String> findWords(char[][] board, String[] words) {
        // Insert each word into the Trie
        for(String word : words) {
            insert(word);
        }

        // Traverse the grid
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[0].length; col++) {
                // Perform DFS for each cell
                dfs(board, row, col, root);
            }
        }

        // Return resulting list
        return result;
    }
}
