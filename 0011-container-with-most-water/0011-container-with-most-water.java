class Solution {
    public int maxArea(int[] height) {
       int right = height.length-1;
       int left = 0; 
       int maxWater = 0;
       while(right>left){
        int width = right-left;
        int minHeight = Math.min(height[right],height[left]);
        int curArea = width*minHeight;
        maxWater = Math.max(maxWater,curArea);
        if(height[right]>height[left]){
            left++;
        }
        else{right--;}
       }
       return maxWater;
    }
}