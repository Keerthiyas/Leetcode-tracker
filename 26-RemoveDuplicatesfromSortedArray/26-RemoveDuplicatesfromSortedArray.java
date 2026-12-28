// Last updated: 12/28/2026, 3:47:18 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int i = 0;
4        for(int j = 1;j<nums.length;j++){
5            if(nums[i]!=nums[j]){
6                i++;
7                nums[i] = nums[j];
8            }
9
10        }
11        return i+1;
12    }
13}