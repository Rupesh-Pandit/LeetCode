class Solution {
    public ArrayList<Edge> graph[];
    public class Edge{
        int src;
        int dst;

        public Edge(int src, int dst){
            this.src = src;
            this.dst = dst;
        }
    }

    public void createGraph(int[][] graphs){
          for(int i=0; i<graphs.length; i++){
            int s = graphs[i][1];
            int d = graphs[i][0];
            graph[s].add(new Edge(s, d));

          }
    }

    public boolean dfs(int curr,Stack<Integer>s, boolean visit[], boolean sa[]){
       
       visit[curr] = true;
       sa[curr] = true;

        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
           if(sa[e.dst]) return true;

            if(!visit[e.dst]){
           if( dfs(e.dst, s, visit, sa)) return true;

            }

        }
            s.add(curr);
        sa[curr] = false;
        return false;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         graph = new ArrayList[numCourses];

         for(int i=0; i< numCourses; i++)
         graph[i] = new ArrayList<>();

         createGraph(prerequisites);

         Stack<Integer> s = new Stack<>();
         boolean visit[] = new boolean[numCourses];
         boolean sa[] = new boolean[numCourses];

         for(int i=0; i<numCourses;i ++){
            if(!visit[i]){
         if(dfs(i, s, visit, sa))
            return new int []{};

            }
         }

         int arr[] = new int[s.size()];
          int k=0;
         while(!s.isEmpty()){
          arr[k++] = s.pop();
         }

         return arr;
    }
}