class Solution {
    int par[], rank[];

    public int find(int x) {
        if (par[x] == x)
            return x;

        return par[x] = find(par[x]);
    }

    public boolean union(int A, int B) {
        int a = find(A);
        int b = find(B);

        if (a == b) {
            return false;
        }
        ;

        if (rank[a] == rank[b]) {
            par[b] = a;
            rank[a]++;

        } else if (rank[a] > rank[b]) {
            par[b] = a;

        } else {
            par[a] = b;
        }
        return true;
    }

    public int maxNumEdgesToRemove(int n, int[][] edges) {
      
        par = new int[n+1];
        rank = new int[n+1];

        for (int i = 1; i <= n; i++)
            par[i] = i;

        int count = 0;

        for (int i = 0; i < edges.length; i++) {
            int type3 = edges[i][0];
            int a = edges[i][1];
            int b = edges[i][2];
            if (type3 == 3) {
                if (union(a, b)) {
                    count++;
                }
            }
        }

        // type 1;

        int []commonPar = par.clone();
        int []commonRank = rank.clone();

        for (int i = 0; i < edges.length; i++) {
            int type1 = edges[i][0];
            int a = edges[i][1];
            int b = edges[i][2];
            if (type1 == 1) {
                if (union(a, b)) {
                    count++;
                }
            }
        }

        int root =find(1);
        for(int i=2;i <=n; i++){
            if(find(i)!=root)
            return -1;
        }

        par = commonPar;
        rank = commonRank;

        for (int i = 0; i < edges.length; i++) {
            int type2 = edges[i][0];
            int a = edges[i][1];
            int b = edges[i][2];
            if (type2 == 2) {
                if (union(a, b)) {
                    count++;
                }
            }
        }

         root = find(1);
        for(int i=2; i<=n; i++){
            if(find(i) != root)
            return -1;
        }

        return edges.length - count;

    }
}