class Solution {
    public void dfs(char ch, boolean visit[][], int a, int b, int i, int j, char[][]grid, int flag[]){
              if(i<0 || j<0 || i>= grid.length || j >= grid[0].length) return ;

              if(ch != grid[i][j]) return ;


              if(visit[i][j]){
                flag[0] = 1;
                return;
              }

              visit[i][j] = true;
              
              if(a!= i || j-1!= b){
                dfs(ch, visit, i, j, i,j-1, grid, flag);
              }

              if(a!= i || j+1 != b)
                 dfs(ch, visit, i, j, i, j+1, grid, flag);

              if(i+1 != a || j != b)
                dfs(ch, visit, i, j, i+1, j, grid, flag);

              if(i-1 != a || j!= b)
              dfs(ch, visit, i, j, i-1, j, grid, flag);
            
    }
    public boolean containsCycle(char[][] grid) {
        boolean visit[][]  = new boolean[grid.length][grid[0].length];
        
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                if(!visit[i][j]){

                char ch = grid[i][j];
                int flag[]={-1};
                
                dfs(ch, visit,i, j, i, j, grid, flag);
                if(flag[0] ==1) return true;

                }
            }
        }
            return false;
    }
}