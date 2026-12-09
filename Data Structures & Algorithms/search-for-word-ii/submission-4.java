class Solution {

    class Trie {

        Map<Character, Trie> children;
        String word;

        public Trie(){
            children = new HashMap<>();
            word = "";
        }

    }

    Trie head;

    public List<String> findWords(char[][] board, String[] words) {
        Trie head = new Trie();
        for(String word : words){
            add(word, head);
        }

        List<String> res = new ArrayList<>();
        int m=board.length, n=board[0].length;
        boolean[][] visited = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                search(board, head, i, j, res, visited);
            }
        }
        return res;
    }

    private void search(char[][] board, Trie node, int i, int j, List<String> res, boolean[][] visited){
        if(i < 0 || j < 0 || i>=board.length || j>=board[i].length) return;
        if(visited[i][j] || !node.children.containsKey(board[i][j])) return;
        visited[i][j] = true;

        Trie next = node.children.get(board[i][j]);
        if(!next.word.isEmpty()){
            res.add(next.word);
            next.word = "";
        }

        search(board, next, i+1, j, res, visited);
        search(board, next, i-1, j, res, visited);
        search(board, next, i, j+1, res, visited);
        search(board, next, i, j-1, res, visited);

        visited[i][j] = false;
    }

    private void add(String word, Trie head){
        Trie cur = head;
        for(char c : word.toCharArray()){
            if(!cur.children.containsKey(c)) cur.children.put(c, new Trie());
            cur = cur.children.get(c);
        }
        cur.word = word;
    }
}
