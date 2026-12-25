class Solution {
    public class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;

        }
    }

    public ArrayList<Edge> graphs[];

    public void createGraph(int[][] graph) {
        for (int i = 0; i < graph.length; i++)
            graphs[i] = new ArrayList<>();

        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                int s = i;
                int d = graph[i][j];

                graphs[s].add(new Edge(s, d));
            }
        }
    }

    public boolean rec(Queue<Integer> q, int bipatit[], boolean []visit) {
                while (!q.isEmpty()) {
            int curr = q.poll();

            if (!visit[curr]) {
                visit[curr] = true;

                for (int i = 0; i < graphs[curr].size(); i++) {
                    Edge e = graphs[curr].get(i);

                    if (bipatit[e.dest] != 0 && bipatit[e.dest] == bipatit[curr])
                        return false;
                    if (bipatit[e.dest] != 0 && bipatit[e.dest] != bipatit[curr])
                        continue;

                    bipatit[e.dest] = (bipatit[curr] == -1) ? -2 : -1;
                    q.add(e.dest);
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        graphs = new ArrayList[graph.length];

        createGraph(graph);

        Queue<Integer> q = new LinkedList<>();
        boolean visit[] = new boolean[graph.length];
        int bipatit[] = new int[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!visit[i]) {
                q.add(i);
                bipatit[i] = -1;
                if (!rec(q, bipatit, visit))
                    return false;
            }
        }



        return true;
    }
}