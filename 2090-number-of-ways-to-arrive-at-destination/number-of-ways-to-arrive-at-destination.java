class Solution {
    int count = 0;
    long min;

    public class Edge {
        int src;
        int dest;
        int wt;

        Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    List<Edge> graph[];

    public void createGraph(int v, int roads[][]) {
        for (int i = 0; i < v; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < roads.length; i++) {
            int s = roads[i][0];
            int d = roads[i][1];
            int w = roads[i][2];

            graph[s].add(new Edge(s, d, w));
            graph[d].add(new Edge(d, s, w));
        }
    }

    public class Pair {
        int n;
        long w;

        Pair(int n, long w) {
            this.n = n;
            this.w = w;
        }
    }

    public int countPaths(int n, int[][] roads) {
        graph = new ArrayList[n];
        createGraph(n, roads);

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Long.compare(a.w, b.w));
        boolean visit[] = new boolean[n];

        pq.offer(new Pair(0, 0));
        long weig[] = new long[n];
        long ways[] = new long[n];
        ways[0] = 1;

        Arrays.fill(weig, Long.MAX_VALUE);
        weig[0] = 0;

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            if (!visit[curr.n]) {
                visit[curr.n] = true;
                for (int i = 0; i < graph[curr.n].size(); i++) {
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int w = e.wt;

                    if (weig[u] + w < weig[v]) {
                        weig[v] = weig[u] + w;
                        ways[v] = ways[u];
                        pq.offer(new Pair(v, weig[v]));

                    } else if (w + weig[u] == weig[v]) {
                        ways[v] = (ways[v] + ways[u]) % 1000000007;
                    }
                }

            }
        }
        return (int) ways[n - 1];
    }
}