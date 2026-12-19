class Solution {
    public int rank[];
    public int par[];

    public void union(int a, int b){
        if(rank[b]== rank[a]){
            par[b] =par[a];
            rank[a]++;
        } else if(rank[b]>rank[a]){
            par[a] = par[b];
        } else{
            par[b]=par[a];
        }
    }

    public int find(int x){
        if(par[x] == x) return x;

        return par[x] = find(par[x]);
    }
    public int[] findRedundantConnection(int[][] edges) {
        int v= edges.length;

        rank = new int[v+1];
        par = new int[v+1];

        for(int i =0; i<v; i++)
        par[i] = i;

         for(int i=0; i<v; i++){
            int a = edges[i][0];
            int b = edges[i][1];

            int A = find(a);
            int B = find(b);

            if(A == B) return new int[]{a, b};

            union(A, B);
         }

         return new int[]{};
    }
}