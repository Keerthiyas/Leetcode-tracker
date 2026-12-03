// Last updated: 12/3/2026, 12:50:01 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max = nums[0];
4        int min = nums[0];
5        int ans = nums[0];
6        for(int i =1;i<nums.length;i++){
7            int curr = nums[i];
8            if(curr<0){
9                int temp = max;
10                max = min;
11                min = temp;
12            }
13            max = Math.max(curr,curr*max);
14            min = Math.min(curr,curr*min);
15            ans = Math.max(max,ans);
16        }
17        return ans;
18      
19        
20    }
21}