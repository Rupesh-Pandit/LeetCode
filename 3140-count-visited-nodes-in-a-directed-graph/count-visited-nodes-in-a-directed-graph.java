class Solution {
    public class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;

        }
    }

    public ArrayList<Edge> graph[];
    public ArrayList<Edge> revGraph[];

    public void createGraph(List<Integer> edges) {
        for (int i = 0; i < edges.size(); i++) {
            graph[i] = new ArrayList<>();
            revGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.size(); i++) {
            int s = i;
            int d = edges.get(i);

            graph[s].add(new Edge(s, d));
            revGraph[d].add(new Edge(d, s));
        }
    }

    public void topSort(int curr, boolean[] visit, Stack<Integer> s) {
        if (!visit[curr]) {
            visit[curr] = true;

            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);

                topSort(e.dest, visit, s);
            }

            s.add(curr);
        }
    }

    public void dfs(int curr, boolean[] visit, ArrayList<Integer> component) {
        if (!visit[curr]) {
            visit[curr] = true;
            component.add(curr);

            for (int i = 0; i < revGraph[curr].size(); i++) {
                Edge e = revGraph[curr].get(i);

                dfs(e.dest, visit, component);
            }
        }
    }

    public int[] countVisitedNodes(List<Integer> edges) {
        int n=edges.size();
         int nodes[] = new int [n];

        graph = new ArrayList[n];
        revGraph = new ArrayList[n];

        createGraph(edges);

        Stack<Integer> s = new Stack<>();
        boolean visit[] = new boolean[n];

        for(int i=0; i<n; i++){
          topSort(i, visit, s);
        }
        Arrays.fill(visit, false);
        ArrayList<Integer> remaining = new ArrayList<>();

        while(!s.isEmpty()){
            int curr = s.pop();

            if(!visit[curr]){
                ArrayList<Integer> component = new ArrayList<>();

            dfs(curr, visit, component);
        if(component.size()>1){
            for(int node:component){
                nodes[node] = component.size();
            }
        } else{
            remaining.add(curr);
        }
            
        }


        }
        for(int i=remaining.size()-1; i>=0; i--){
            int curr = remaining.get(i);
            nodes[curr] = 1+nodes[edges.get(curr)];
        }
        return nodes;
    }
}