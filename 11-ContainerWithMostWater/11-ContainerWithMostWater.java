// Last updated: 12/28/2026, 2:50:10 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int l = 0;
4        int r = height.length-1;
5        int maxi = 0;
6        while(l<r){
7            maxi = Math.max(maxi,Math.min(height[l],height[r])*(r-l));
8            if(height[l]<height[r])
9                l++;
10            else
11                r--;
12
13        }
14        return maxi;
15
16        
17    }
18}