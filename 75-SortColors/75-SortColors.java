// Last updated: 12/4/2026, 9:32:39 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        int left = 0;
4        int right = nums.length - 1;
5        int mid = 0;
6        while(mid<=right){
7            if(nums[mid] == 0){
8                int temp = nums[mid];
9                nums[mid] = nums[left];
10                nums[left] = temp;
11                left++;
12                mid++;
13            }
14            else if(nums[mid] == 1){
15                mid++;
16            }
17            else {
18                int temp = nums[mid];
19                nums[mid] = nums[right];
20                nums[right] = temp;
21
22                right--;
23            }
24        }
25        
26        
27    }
28}