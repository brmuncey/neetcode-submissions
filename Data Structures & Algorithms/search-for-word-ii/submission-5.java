class Solution {
    class Trie {
        Map<Character, Trie> children;
        String word;

        public Trie(){
            this.children = new HashMap<>();
            this.word = "";
        }
    }

    Trie node;

    public List<String> findWords(char[][] board, String[] words) {
        node = new Trie();
        populate(node, words);

        int m=board.length, n=board[0].length;
        List<String> res = new ArrayList<>();
        boolean[][] visited = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                search(board, visited, res, i, j, node);
            }
        }
        return res;
    }

    private void search(char[][] board, boolean[][] visited, List<String> res, int i, int j, Trie node){
        if(i < 0 || j < 0 || i >= board.length || j >= board[i].length) return;
        if(visited[i][j] || !node.children.containsKey(board[i][j])) return;
        visited[i][j] = true;
        Trie next = node.children.get(board[i][j]);
        if(!next.word.isEmpty()){
            res.add(next.word);
            next.word = "";
        }

        search(board, visited, res, i+1, j, next);
        search(board, visited, res, i-1, j, next);
        search(board, visited, res, i, j+1, next);
        search(board, visited, res, i, j-1, next);

        visited[i][j] = false;
    }

    private void populate(Trie head, String[] words){
        for(String s : words){
            Trie cur = head;
            for(char c : s.toCharArray()){
                if(!cur.children.containsKey(c)) cur.children.put(c, new Trie());
                cur = cur.children.get(c);
            }
            cur.word = s;
        }
    }
}
