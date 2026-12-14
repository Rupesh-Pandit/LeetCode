class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count=0;
        Arrays.sort(intervals, (a, b)->a[1]-b[1]);

        int i=0, endElement =intervals[0][1];

        while(i+1< intervals.length){
            if(intervals[i+1][0] >= endElement){
                endElement = intervals[i+1][1];
            } else {
                count ++;
            }
            i++;
        }
        return count;
    }
}