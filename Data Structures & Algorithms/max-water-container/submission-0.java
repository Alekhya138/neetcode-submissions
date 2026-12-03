class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int r= heights.length-1;
        int maxarea =0;
        while(l < r){
            int w = r-l;
            int h = Math.min(heights[l] , heights[r]);
            int area = w * h;
            maxarea= Math.max(area , maxarea);
            if(heights[l] <=heights[r]){
                l+=1;
            }
            else{
                r-=1;
            }
            
        }
      return maxarea;  
    }
}
