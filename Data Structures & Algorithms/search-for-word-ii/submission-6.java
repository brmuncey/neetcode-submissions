class Solution {

    public class Trie {
        Map<Character, Trie> children;
        String word;

        public Trie(){
            this.children = new HashMap<>();
            this.word = "";
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        Trie root = new Trie();
        populate(words, root);

        List<String> res = new ArrayList<>();
        int m=board.length, n=board[0].length;
        boolean[][] visited = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                search(board, res, visited, i, j, root);
            }
        }
        return res;
    }

    private void search(char[][] board, List<String> res, boolean[][] visited, int i, int j, Trie node){
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) return;
        if(visited[i][j] || !node.children.containsKey(board[i][j])) return;

        visited[i][j] = true;
        Trie next = node.children.get(board[i][j]);
        if(!next.word.isEmpty()){
            res.add(next.word);
            next.word = "";
        }

        search(board, res, visited, i+1, j, next);
        search(board, res, visited, i-1, j, next);
        search(board, res, visited, i, j+1, next);
        search(board, res, visited, i, j-1, next);
        visited[i][j] = false;
    }

    private void populate(String[] words, Trie root){
        for(String s : words){
            Trie cur = root;
            for(char c : s.toCharArray()){
                if(!cur.children.containsKey(c)) cur.children.put(c, new Trie());
                cur = cur.children.get(c);
            }
            cur.word = s;
        }
    }
}
