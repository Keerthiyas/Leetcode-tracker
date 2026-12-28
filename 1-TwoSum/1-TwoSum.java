// Last updated: 12/28/2026, 11:28:14 AM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        
4       HashMap<Integer,Integer> map = new HashMap<>();
5       for(int i = 0;i<nums.length;i++){
6        int need = target - nums[i];
7        if(map.containsKey(need)){
8            return new int[]{map.get(need),i};
9        }
10        map.put(nums[i], i);
11       }
12       return new int[]{};
13    }
14}