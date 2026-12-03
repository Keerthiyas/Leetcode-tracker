// Last updated: 12/3/2026, 1:35:02 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int left = 0;
4        int right = nums.length-1;
5        while(left<right){
6            int sum = nums[left] + nums[right];
7            if(sum == target){
8                return new int[]{left +1,right+1};
9            }
10            if(sum <target){
11                left++;
12            }
13            else{
14                right--;
15            }
16        }
17        return new int[]{-1, -1};
18        
19    }
20}