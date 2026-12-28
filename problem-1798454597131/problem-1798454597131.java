// Last updated: 12/28/2026, 4:13:17 PM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int n = nums.length;
4        int l = 0;
5        int r = n-1;
6        int res[] = new int [n];
7        for(int i = n-1;i>=0;i--){
8            int left = nums[l] * nums[l];
9            int right = nums[r] * nums[r];
10            if(left >right){
11                res[i] = left;
12                l++;
13
14            }
15            else {
16                res[i] = right;
17                r--;
18            }
19        }
20        return res;
21        
22    }
23}