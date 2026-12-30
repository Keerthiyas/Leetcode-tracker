// Last updated: 12/30/2026, 9:41:25 PM
1class Solution {
2    public int[] findErrorNums(int[] nums) {
3
4        HashMap<Integer, Integer> map = new HashMap<>();
5
6        for(int n : nums){
7            map.put(n, map.getOrDefault(n, 0) + 1);
8        }
9
10        int duplicate = 0;
11        int missing = 0;
12
13        for(int i = 1; i <= nums.length; i++){
14
15            if(!map.containsKey(i)){
16                missing = i;
17            }
18            else if(map.get(i) > 1){
19                duplicate = i;
20            }
21        }
22
23        return new int[]{duplicate, missing};
24    }
25}