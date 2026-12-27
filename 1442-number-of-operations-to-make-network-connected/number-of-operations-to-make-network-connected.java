class Solution {
    int Node;
    int par[], rank[];
    public int find(int x){
        if(par[x] == x) return x;

        return par[x] = find(par[x]);
    }

    public void union(int A, int B){
        int a  = find(A);
        int b = find(B);

        if(a ==b) {
            Node++;
            return;
        }

        if(rank[a] == rank[b]){
            par[b] = a;
            rank[a]++;
        } else if(rank[a] > rank[b]){
            par[b] = a;
        } else {
            par[a] = b;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        Node = 0;
        par  = new int[n];
        rank = new int[n];

        for(int i=0; i<n; i++)
        par[i] = i;

        for(int[]con:connections){
            int row = con[0];
            int col = con[1];

            union(row, col);
        }
        int count=0;

        for(int i=0; i<n; i++){
            if( find(i) == i){
                count++;
            }
        }

         if(Node < count-1) return -1;
        return count-1;
    }
}