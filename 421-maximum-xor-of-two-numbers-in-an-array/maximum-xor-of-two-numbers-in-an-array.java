class Solution {
    public class Node{
        Node children[]= new Node[2];

        public Node(){
            children[0]= null;
            children[1] = null;

        }
    }
    Node root = new Node();

    public void insert(int num){
        Node curr= root;

        for(int i=31; i>=0; i--){
            int bit = (num >>i) & 1;

            if(curr.children[bit] == null)
            curr.children[bit] = new Node();

            curr = curr.children[bit];
        }
    }

    public int findMax(int num){
        int maxOr =0;
        Node curr = root;
            for(int i=31; i>=0; i--){
                int bit = (num >> i) &1;
                int opposite = 1-bit;
                if(curr.children[opposite] != null){
                    maxOr |= (1<<i);
                    curr = curr.children[opposite];
                } else 
                 curr = curr.children[bit];

            }
        
        return maxOr;
    }
    public int findMaximumXOR(int[] nums) {
        for(int num:nums) insert(num);
        int max =0;

        for(int i=0; i<nums.length; i++){
            max = Math.max(max, findMax(nums[i]));
        }
        return max;
    }
}