// Last updated: 12/31/2026, 11:56:00 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int total =0;
4        int leftSum = 0;
5         for(int n :nums){
6                total +=n;
7            }
8        for(int i = 0; i < nums.length; i++){
9
10        int rightSum = total - leftSum - nums[i];
11
12    if(leftSum == rightSum){
13        return i;
14    }
15
16    leftSum += nums[i];
17}
18return -1;
19        
20    }
21}