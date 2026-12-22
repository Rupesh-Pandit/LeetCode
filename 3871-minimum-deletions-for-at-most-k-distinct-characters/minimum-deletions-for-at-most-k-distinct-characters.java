class Solution {
     public class Pair{
        char ch;
        int freq;

        Pair(char ch, int freq){
            this.ch = ch;
            this.freq = freq;
        }
     }
    public int minDeletion(String s, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b)-> Integer.compare(a.freq, b.freq));
        int f[] = new int[26];
        for(int i=0; i<s.length(); i++){
            f[s.charAt(i) -'a']++;
        }

        for(int i=0; i<26; i++){
            if(f[i] !=0){
                pq.add(new Pair((char) (i+'a'), f[i]));
            }
        }

    int ans =0;
        while(pq.size()>k){
            ans += pq.poll().freq;
        }
        return ans;
    }
}