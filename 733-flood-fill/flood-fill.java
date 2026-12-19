class Solution {
public void floodHelper(int [][]image, int sr, int sc,int oriColor, int color,  boolean visit [][]){
    if(sc >=image[0].length || sr>= image.length || sc<0 || sr <0) return;
    
    if(visit[sr][sc]  || image[sr][sc] != oriColor) return ;

    visit[sr][sc] = true;
    image[sr][sc] = color;
    floodHelper(image, sr-1, sc,oriColor, color, visit);
    floodHelper(image, sr+1, sc,oriColor, color, visit);
    floodHelper(image, sr, sc-1,oriColor, color, visit);
    floodHelper(image, sr, sc+1,oriColor, color, visit);

}
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean visit[][] = new boolean[image.length][image[0].length];

        floodHelper(image, sr, sc,image[sr][sc], color, visit);
        return image;
    }
}