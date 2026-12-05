// Last updated: 12/5/2026, 10:59:42 PM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int min = Integer.MAX_VALUE;
4        int left = 0;
5        int sum = 0;
6        boolean found = false;
7        for(int right = 0;right<nums.length;right++){
8            sum = sum +nums[right];
9
10            while(sum>=target){
11                min = Math.min(min,right-left+1);
12                sum = sum - nums[left];
13                left++;
14                 found = true;
15            }
16
17          
18        }
19        if(found)
20            return min;
21        else
22            return 0;
23        
24    }
25}