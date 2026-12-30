// Last updated: 12/30/2026, 9:07:58 AM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k = k%n;
5        reverse(nums,0,n-1);
6        reverse(nums,0,k-1);
7        reverse(nums,k,n-1);
8
9
10        
11    }
12    public void reverse (int nums[],int left,int right){
13        while(left<right){
14            int temp = nums[right];
15            nums[right] = nums[left];
16            nums[left] = temp;
17
18            left++;
19            right--;
20        }
21    }
22}