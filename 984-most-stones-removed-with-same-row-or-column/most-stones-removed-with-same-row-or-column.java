class Solution {
    public int par[],rank[];

    public int find(int x){
        if(par[x] == x) return x;

        return par[x] = find(par[x]);
    } 

    public void union(int A, int B){
        int a = find(A);
        int b = find(B);

        if(a == b) return;

        if(rank[a]== rank[b]){
            par[b] = a;
            rank[a]++;
        } else if(rank[a]> rank[b]){
            par[b] = a;
        } else {
            par[a] = b;
        }
    }


    public int removeStones(int[][] stones) {
        int max = 10001*2;

        par = new int[max];
        rank = new int[max];
        for(int i=0; i<max; i++)
        par[i] = i;

        boolean visit[] = new boolean[max];

        for(int []stone:stones){
            int row = stone[0];
            int col = stone[1]+10001;

            union(row, col);

            visit[row] = true;
            visit[col] = true;
        }

        int component =0;

        for(int i=0; i<max; i++){
            if(visit[i] && par[i] == i)
            component++;
        }

        return stones.length -component;
    }
}