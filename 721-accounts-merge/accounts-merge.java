class Solution {
    int par[], rank[];

    public int find(int x){
        if(par[x]==x) return x;

        return par[x]= find(par[x]);
    }

    public void union(int A, int B){
        int a = find(A);
        int b = find(B);

        if(a == b) return;

        if(rank[a] == rank[b]){
            par[b] =  a;
            rank[a]++;
        } else if(rank[a]>rank[b]){
            par[b] = a;
        } else {
            par[a] = b;
        }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n= accounts.size();
        par = new int[n];
        rank = new int[n];

        for(int i=0; i<n; i++)
        par[i] =i;

        HashMap<String, Integer> map = new HashMap<>();
        List<List<String>>list= new ArrayList<>();

        for(int i=0; i<n; i++)
        list.add(new ArrayList<>());

        for(int i=0; i<n; i++){
            for(int j=0; j<accounts.get(i).size(); j++){
                if(j ==0) continue;
                String s = accounts.get(i).get(j);

                if(map.containsKey(s)){
                    int a= map.get(s);
                    union(a, i);
                } else {
                    map.put(s, i);
                }
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<accounts.get(i).size(); j++){
                if(j==0) continue;

                String s = accounts.get(i).get(j);

                if(map.containsKey(s)){
                    int a = map.get(s);
                    int par = find(a);
                    
                    if(!list.get(par).contains(s))
                    list.get(par).add(s);
                }
            }
        }

        for(int i=0; i<n; i++){
            Collections.sort(list.get(i));
        }

        for(int i=0;i<n; i++){
            if(list.get(i).size() != 0)
            list.get(i).add(0, accounts.get(i).get(0));
        }
        
        for(int i=0; i<list.size(); i++){
            if(list.get(i).size()==0){
                list.remove(i);
                i--;
            }
        }
       return list;
    }
}