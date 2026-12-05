// Last updated: 12/5/2026, 9:47:22 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max = 0;
4        int count = 0;
5        for (int i = 0;i<nums.length;i++){
6            if(nums[i]==1){
7                count++;
8            }
9            else {
10                count = 0;
11
12            }
13            max = Math.max(max,count);
14        }
15        return max;
16        
17    }
18}