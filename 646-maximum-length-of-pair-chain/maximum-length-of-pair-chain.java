class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b)-> a[1]-b[1]);
        int count=1, i=0, endElement=pairs[0][1];


        while(i+1<pairs.length){
            if(pairs[i+1][0] >endElement){
                count++;
                endElement = pairs[i+1][1];
            }
            i++;
        }
        return count;
    }
}