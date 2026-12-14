class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->Integer.compare(a[1],b[1]));

        long endElement = points[0][1];
        int i=0, count =1;

        while(i+1<points.length){
               if((long)points[i+1][0]<=endElement){
                i++;
                    continue;
               }  else {
                count++;
                endElement =(long) points[i+1][1];
               }
               i++;
        }
        return count;
    }
}