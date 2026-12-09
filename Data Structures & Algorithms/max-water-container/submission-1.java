class Solution {
    public int maxArea(int[] heights) {
        int start=0;
        int end=heights.length-1;
        int maxArea=0;
        while(start<end){
            int length=end-start;
            int height=Math.min(heights[start],heights[end]);
            int area=length*height;
            if(area>maxArea){
                maxArea=area;
            }
            if(heights[start]>heights[end]){
                end--;
            }else{
                start++;
            }
        }
        return maxArea;
        
    }
}
