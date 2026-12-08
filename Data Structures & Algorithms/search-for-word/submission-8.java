class Solution {
    public boolean exist(char[][] board, String word) {
        int m=board.length, n=board[0].length;
        boolean[][] visited = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!visited[i][j] && board[i][j] == word.charAt(0)){
                    if(search(board, word, visited, i, j, 0)) return true;
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, String word, boolean[][] visited, int i, int j, int ind){
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;
        if(ind >= word.length() || visited[i][j] || word.charAt(ind) != board[i][j]) return false;
        if(ind == word.length()-1) return true;
        visited[i][j] = true;
        ind++;
        boolean res = search(board, word, visited, i+1, j, ind) ||
                    search(board, word, visited, i-1, j, ind) ||
                    search(board, word, visited, i, j+1, ind) ||
                    search(board, word, visited, i, j-1, ind);
        visited[i][j] = false;
        return res;
    }
}
