class Solution {
    public class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    ArrayList<Edge> graph[];
    ArrayList<Edge> revGraph[];

    public void createGraph(int[] edges) {
        for (int i = 0; i < edges.length; i++) {
            graph[i] = new ArrayList<>();
            revGraph[i] = new ArrayList<>();

        }

        for (int i = 0; i < edges.length; i++) {
            int s = i;
            int d = edges[i];
            if (d != -1) {
                graph[s].add(new Edge(s, d));
                revGraph[d].add(new Edge(d, s));
            }

        }
    }

    public void topSort(Stack<Integer> s, int curr, boolean visit[]) {
        if (!visit[curr]) {
            visit[curr] = true;

            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                topSort(s, e.dest, visit);
            }
        s.add(curr);
        }

    }

    public void dfs(int curr, boolean[] visit, int count[]) {
        if (!visit[curr]) {
            visit[curr] = true;
            count[0]++;

            for (int i = 0; i < revGraph[curr].size(); i++) {
                Edge e = revGraph[curr].get(i);

                dfs(e.dest, visit, count);
            }

        }
    }

    public int longestCycle(int[] edges) {
        int n = edges.length;
        graph = new ArrayList[n];
        revGraph = new ArrayList[n];

        Stack<Integer> s = new Stack<>();
        boolean[] visit = new boolean[n];

        createGraph(edges);

        for (int i = 0; i < n; i++)
            topSort(s, i, visit);

        int ans = 0;
        Arrays.fill(visit, false);

        while(!s.isEmpty()) {
            int curr = s.pop();
            if (!visit[curr]) {
                int count[]= {0};
                dfs(curr, visit, count);
                ans = Math.max(count[0], ans);
            }
        }

        return ans == 1 ? -1 : ans;
    }
}