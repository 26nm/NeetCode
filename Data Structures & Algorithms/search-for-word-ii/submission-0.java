/**
* PROMPT:
* Given 2D grid of characters board and list of strings words,
* return all words present in grid
*
* CONSTRAINTS:
* 1 <= board.length <= 12
* board[i] consists of only lowercase
* 1 <= words.length <= 30,000
* 1 <= words[i].length <= 10
* words[i] consists of only lowercase
* All strings in words distinct
*
* ALGORITHM:
* 1. use trie to store each word
* 2.
*/
class Solution {
    // inner class TrieNode
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    // define the root
    private final TrieNode root = new TrieNode();

    // store result
    private final List<String> result = new ArrayList<>();

    // get list of words in board
    public List<String> findWords(char[][] board, String[] words) {
        // insert each word from input
        for(String word : words) {
            insert(word);
        }

        // perform dfs on the board
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[0].length; col++) {
                dfs(board, row, col, root);
            }
        }

        // return resulting list
        return result;
    }

    // insert word into Trie
    private void insert(String word) {
        // start at the root
        TrieNode current = root;

        // iterate through current word, char-by-char
        for(char c : word.toCharArray()) {
            // convert each char to ascii index
            int index = c - 'a';

            // make new node for this index if one doesn't exist
            if(current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            // move to node of current char
            current = current.children[index];
        }

        // set current's word flag to input
        current.word = word;
    }

    // perform dfs
    private void dfs(
        char[][] board,
        int row,
        int col,
        TrieNode node
    ) {
        // if row and col are out-of-bounds,
        // or cell visited, stop
        if(row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length ||
            board[row][col] == '#') return;

        // get current char
        char c = board[row][col];

        // find the next char
        TrieNode next = node.children[c - 'a'];

        // if next char does not exist, stop
        if(next == null) return;

        // if next word exists, add it to result
        if(next.word != null) {
            result.add(next.word);

            // null word flag to avoid reusing
            next.word = null;
        }

        // mark current cell visited
        board[row][col] = '#';

        // dfs in 4 directions
        dfs(board, row + 1, col, next);
        dfs(board, row - 1, col, next);
        dfs(board, row, col + 1, next);
        dfs(board, row, col - 1, next);

        // restore cell to its original state
        board[row][col] = c;
    }
}
