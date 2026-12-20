class Solution {

    public int[][] updateMatrix(int[][] mat) {
      
      int [][] dist= new int[mat.length][mat[0].length];
      int row = mat.length, col = mat[0].length;
      Queue<int[]> q = new LinkedList<>();

      for(int i=0; i<row; i++){
        for(int j=0; j<col; j++){
            if(mat[i][j] == 0){
                dist[i][j] =0;
              q.add(new int[]{i, j});
            } else
                dist[i][j] =-1;
        }
      }
int dr[]={-1, 0, 1, 0};
int dc[] = {0, -1, 0, 1};
      while(!q.isEmpty()){
         int dire [] = q.poll();
         int r= dire[0];
         int c = dire[1];

         for(int i=0; i<4; i++){
            int nr = r+dr[i];
            int nc = c+dc[i];

            if(nr>=0 && nr<row && nc<col && nc>=0 && dist[nr][nc]== -1){
                q.offer(new int[]{nr, nc});
                dist[nr][nc] = dist[r][c]+1;
            }
         }
      }
      return dist;
    }
}