class Solution {
    int v;

    public class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    ArrayList<Edge> graph[];

    public void createGraph(int[][] trust) {
        graph = new ArrayList[v + 1];
        for (int i = 1; i <= v; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < trust.length; i++) {
            int s = trust[i][0];
            int d = trust[i][1];

            graph[s].add(new Edge(s, d));
        }
    }

    public int findJudge(int n, int[][] trust) {
        v = n;
        createGraph(trust);
        int outDeg[] = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            outDeg[i] = graph[i].size();
        }
        int flag = -1;
        for (int i = 1; i <= n; i++) {
            if (outDeg[i] == 0)
                flag = i;
        }

        if (flag == -1)
            return -1;

        for (int i = 1; i <= n; i++) {

            if (i != flag) {
                   int flag2=-1;
                for (int j = 0; j < graph[i].size(); j++) {
                    Edge e = graph[i].get(j);
                    if (e.dest == flag)
                        flag2=0;
                }

                if(flag2 ==-1) return -1;
               
            }
        }

        return flag;
    }
}