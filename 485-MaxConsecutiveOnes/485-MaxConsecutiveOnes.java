// Last updated: 12/5/2026, 10:10:55 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max = 0;
4        int left = 0;
5        for (int r = 0;r<nums.length;r++){
6            if(nums[r]==0){
7                left = r+1;
8            }
9            max = Math.max(max,r-left+1);
10           
11        }
12        return max;
13        
14    }
15}