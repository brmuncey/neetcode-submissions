class Solution {
    public int numIslands(char[][] grid) {
        int m=grid.length, n=grid[0].length, count=0;

        boolean[][] visited = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    count++;
                    search(grid, visited, i, j);
                }
            }
        }
        return count;
    }

    private void search(char[][] grid, boolean[][] visited, int i, int j){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[i].length) return;
        if(visited[i][j] || grid[i][j] != '1') return;
        visited[i][j] = true;

        search(grid, visited, i+1, j);
        search(grid, visited, i-1, j);
        search(grid, visited, i, j+1);
        search(grid, visited, i, j-1);
    }
}
