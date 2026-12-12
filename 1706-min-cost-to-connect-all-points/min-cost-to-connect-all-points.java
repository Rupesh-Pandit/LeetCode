class Solution {
    public int minCostConnectPoints(int[][] points) {
        int len = points.length;
        boolean [] visit = new boolean[len];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);

        int count =0;
        int sum =0;

        pq.add(new int[]{0,0});

        while(!pq.isEmpty() && count <len){
            int curr[] = pq.poll();

            int wt = curr[1];
            int u = curr[0];

            if(!visit[u]){
                visit[u]=true;
                sum += wt;
                count++;

                for(int v =0; v<len; v++){
                    int wgt = Math.abs(points[v][0] -points[u][0])  +
                                Math.abs(points[v][1] -points[u][1]);
                    pq.offer(new int[]{v, wgt});
                }
            } 
        }

        return sum;
    }
}