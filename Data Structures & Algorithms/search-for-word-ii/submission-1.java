/*
* PROMPT:
* Given a 2D grid of characters board and list of strings words, return
* all words present in grid
*
* CONSTRAINTS:
* 1 <= board.length, board[i].length <= 12
* board[i] consists only of lowercase English letter
* 1 <= words.length <= 30,000
* 1 <= words[i].length <= 10
* words[i] consists only of lowercase English letters
* All strings within words are distinct
*
* ALGORITHM:
* 1. Build a trie to store the words
*    -define the root
* 2. Insert each word into the trie:
*    -start at the root
*    -convert each char to ascii index
*    -if node for ascii index doesn't exist yet, make new one
*    -point current node to this node
*    -mark the final node's isWord to true
*    -stop
* 3. Perform DFS on each word:
*    -if no next char exists, stop
*    -otherwise, repeat
*    -dfs in all 4 directions
*    -mark cell as visited
* 4. Return resulting list
*/
class Solution {
    // Inner node class TrieNode
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    // Define the root
    private final TrieNode root = new TrieNode();

    // Define a list to hold result
    private final List<String> result = new ArrayList<>();

    // Find words in the board
    public List<String> findWords(char[][] board, String[] words) {
        // Insert each word from input into the Trie
        for(String word : words) {
            insert(word);
        }

        // Traverse the grid and perform DFS
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[0].length; col++) {
                // Perform DFS on each row and col
                dfs(board, row, col, root);
            }
        }

        // Return resulting list
        return result;
    }

    // Insert words into Trie
    private void insert(String word) {
        // Start at the root
        TrieNode current = root;

        // Iterate through current word, char-by-char
        for(char c : word.toCharArray()) {
            // Convert each char to ASCII index
            int index = c - 'a';

            // Make new node for this index if one doesn't exist
            if(current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            // Move to node of current char
            current = current.children[index];
        }

        // Set current word's flag to input
        current.word = word;
    }

    // Perform DFS
    private void dfs(
        char[][] board,
        int row,
        int col,
        TrieNode node
    ) {
        // If row and col are out-of-bounds
        // or cell visited, stop
        if(row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length ||
            board[row][col] == '#') return;

        // Get current char
        char c = board[row][col];

        // Find next char
        TrieNode next = node.children[c - 'a'];

        // If next char does not exist, stop
        if(next == null) return;

        // If next word exists, add it to result
        if(next.word != null) {
            result.add(next.word);

            // Set word flag to null to avoid reusing
            next.word = null;
        }

        // Mark current cell visited
        board[row][col] = '#';

        // DFS in 4 directions
        dfs(board, row + 1, col, next);
        dfs(board, row - 1, col, next);
        dfs(board, row, col + 1, next);
        dfs(board, row, col - 1, next);

        // Restore cell to its original state
        board[row][col] = c;
    }
}
