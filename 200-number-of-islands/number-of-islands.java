class Solution {
    public void bfs(char grid[][], boolean [][]visit, int i, int j){
        if(visit[i][j]) return ;

        visit[i][j] = true;

        // left 
        if(i-1>=0 && grid[i-1][j] == '1') bfs(grid, visit, i-1, j);
        // right
        if(i+1 <grid.length && grid[i+1][j]=='1') bfs(grid, visit, i+1, j);
        // up
        if(j+1<grid[0].length && grid[i][j+1] == '1') bfs(grid, visit, i, j+1);
        // down
        if(j-1>=0 && grid[i][j-1] == '1') bfs(grid, visit, i, j-1);

    }
    public int numIslands(char[][] grid) {
        int n= grid.length, m =grid[0].length;
        boolean visit[][] =new boolean[n][m];

        int count =0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(!visit[i][j] && grid[i][j]== '1'){
                    count ++;
                    bfs(grid, visit, i, j);
                }
            }
        }
        return count;
    }
}