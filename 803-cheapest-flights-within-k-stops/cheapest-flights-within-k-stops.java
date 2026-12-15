class Solution {
    public class Edge{
        int s;
        int d;
         int wt;

         public Edge(int s, int d, int wt){
            this.s= s;
            this.d = d;
            this.wt = wt;
         }
    }

         public void createGraph(int flights[][], ArrayList<Edge> graph[]){

            for(int i=0; i<graph.length; i++){
                graph[i]= new ArrayList<>();
            }
             for(int i=0; i<flights.length; i++){
                int s = flights[i][0];
                int d = flights[i][1];
                int wt =flights[i][2];

                Edge e = new Edge(s, d,wt);
                graph[s].add(e);
             }
         }
    

    public class info{
        int v;
        int cost;
        int stops;

        public info(int v, int cost, int stops){
            this.v = v;
            this.cost = cost;
            this.stops = stops;
        }
    }

    public int  cheapestFlight ( ArrayList<Edge> graph[], int src, int dst, int k){
        int dist[] = new int [graph.length];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] =0;

        Queue<info> q = new LinkedList<>();

        q.add(new info(src, 0, 0));

        while(!q.isEmpty()){
            info curr = q.remove();

            if(curr.stops> k) break;

            for(int i=0; i<graph[curr.v].size(); i++){
                Edge e = graph[curr.v].get(i);

                int u = e.s;
                int v = e.d;
                int w = e.wt;
                if(curr.cost + w < dist[v]){
                dist[v] = curr.cost+w;
                q.add(new info(v, dist[v], curr.stops+1));
                }

            }
        }
if(dist[dst]!= Integer.MAX_VALUE) return dist[dst]; else return -1;

    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<Edge> graph[] = new ArrayList [n];
        createGraph(flights, graph);

        return cheapestFlight(graph, src, dst, k);
    }
}