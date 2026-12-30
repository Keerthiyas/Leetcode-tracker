// Last updated: 12/30/2026, 11:03:33 PM
1class Solution {
2    public int areaOfMaxDiagonal(int[][] di) {
3        int maxdia = 0;
4        int maxarea= 0;
5        for(int i = 0;i<di.length;i++){
6            
7            int length = di[i][0];
8            int width = di[i][1];
9
10            int diagonal = length * length + width * width;
11            int area = length * width;
12            if(diagonal >maxdia){
13                maxdia = diagonal;
14                maxarea = area;
15            }
16            else if(maxdia == diagonal){
17                maxarea = Math.max(area,maxarea);
18            }
19
20        }
21        return maxarea;
22    }
23}