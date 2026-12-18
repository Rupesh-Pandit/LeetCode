class Solution {
    public class Edge{
        int src;
        int dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }

    ArrayList<Edge>graph[];

    public void createGraph(List<List<Integer>> rooms){
        for(int i=0;i<rooms.size(); i++ ){
            for(int j=0;j<rooms.get(i).size(); j++){
                int s = i;
                int d = rooms.get(i).get(j);
                graph[s].add(new Edge(s, d));
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        graph = new ArrayList[rooms.size()];

        for(int i=0; i<rooms.size(); i++)
           graph[i] = new ArrayList<>();

        createGraph(rooms);

        boolean visit[]= new boolean[rooms.size()];
        Queue<Integer> q= new LinkedList<>();
        q.offer(0);

        while(!q.isEmpty()){
            int curr = q.poll();

            if(!visit[curr]){
                visit[curr]= true;
                for(int i=0; i<graph[curr].size(); i++){
                   Edge e = graph[curr].get(i);

                   q.offer(e.dest);
                }
            }
        }
        for(int i=0;i <visit.length; i++){
            if(!visit[i]) return false;
        }

        return true;
    }
}