// Last updated: 12/2/2026, 10:44:09 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int max = Integer.MIN_VALUE;
4        int sum = 0;
5        for(int i =0;i<nums.length;i++){
6            sum += nums[i];
7            if (sum >max){
8                max = sum;
9            }
10            if(sum<0){
11                sum =0;
12            }
13        }
14        return max;
15        
16    }
17}