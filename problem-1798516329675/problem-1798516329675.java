// Last updated: 12/29/2026, 9:22:09 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int l = nums.length;
4        int  esum = l*(l+1)/2;
5        int sum = 0;
6        for (int  i = 0 ;i<l;i++){
7            sum+=nums[i];
8        }
9        return esum-sum;
10        
11    }
12}