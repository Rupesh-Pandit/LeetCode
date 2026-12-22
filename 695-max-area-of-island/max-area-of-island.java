class Solution {
    public void bfs(int grid[][], boolean [][]visit, int i, int j, int[] area){
        if(i>=visit.length || i<0 || j>=visit[0].length || j<0 ) return ;

        if(visit[i][j] || grid[i][j]== 0) return ;

        visit[i][j] = true;
        area[0]++;
    
        bfs(grid, visit, i-1, j, area);
        bfs(grid, visit, i+1, j, area);
        bfs(grid, visit, i, j+1, area);
        bfs(grid, visit, i, j-1, area);
    }
   
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        boolean visit[][] = new boolean[n][m];

        int area = 0, ans[] = { 0 };
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!visit[i][j] && grid[i][j] == 1) {
                    ans[0] = 0;
                    bfs(grid, visit, i, j, ans);
                    area = Math.max(area, ans[0]);
                }
            }
        }
        return area;
    }
}