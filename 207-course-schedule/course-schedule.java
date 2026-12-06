class Solution {
    public class Edge{
        int src;
        int dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;

        }
    }
    
        public  void createGraph(int [][]courses, int v, ArrayList<Edge> graph[]){
           for(int i =0; i< v; i++){
            graph[i] =new  ArrayList<>();
           }
            for(int i =0; i<courses.length; i++){
                 int src = courses[i][1];
                 int dest = courses[i][0];

                 graph[src].add(new Edge(src, dest));
            }
        }


    public static boolean isCycle(ArrayList<Edge> graph[],boolean visit[], boolean stack[], int curr){

        if(!visit[curr]){
       visit[curr] = true;
       stack[curr] = true;
       
       for(int i=0; i< graph[curr].size(); i++){
        Edge e = graph[curr].get(i);
        if(stack[e.dest]) return true;

        if(isCycle(graph, visit, stack, e.dest)) return true;
         
       
     }
       stack[curr] = false;

        }
       return false;

    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<Edge> graph[] = new ArrayList[numCourses];
        int n = numCourses;

        boolean visit[] = new boolean[n];
        boolean stack[] = new boolean [n];

        createGraph(prerequisites, n, graph);
        for(int i=0;i< n; i++){
            if(!visit[i]){
               if( isCycle(graph, visit, stack, i)) return false;
            }
        }
        return true;
        
    }
}