class Solution {
    public class Edge{
        int src;
        int dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
    ArrayList<Edge> graph[];
    public void dfs(int curr, boolean visit[], ArrayList<Edge>graph[]){
        if(visit[curr]) return;

        visit[curr] = true;

        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            dfs(e.dest, visit, graph);
        }
    }

    public void createGraph(int [][] isConnected){
        for(int i=0; i<isConnected.length; i++){
            for(int j=0; j<isConnected[0].length; j++){
                if(isConnected[i][j] !=0 && i!=j){
                    int s = i;
                    int d = j;

                    graph[s].add(new Edge(s, d));
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        graph = new ArrayList[isConnected.length];
        boolean visit[]= new boolean[isConnected.length];

        for(int i=0; i<isConnected.length; i++)
        graph[i] = new ArrayList<>();

        createGraph(isConnected);
        int count =0;
        for(int i=0; i<visit.length; i++){
            if(!visit[i]){
                count++;
                dfs(i, visit, graph);
            }
        }
      return count;
    }
}