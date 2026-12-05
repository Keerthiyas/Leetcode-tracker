// Last updated: 12/5/2026, 10:35:21 PM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        if(k<=1){
4            return 0;
5        }
6        int left = 0;
7        int pro = 1;
8        int count = 0;
9        for(int right = 0;right<nums.length;right++){
10            pro *=nums[right];
11
12            while(pro>=k){
13                pro/=nums[left];
14                left++;
15            }
16
17            count+= right-left+1;
18        }
19        return count;
20        
21    }
22}