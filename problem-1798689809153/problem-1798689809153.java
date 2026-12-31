// Last updated: 12/31/2026, 9:33:29 AM
1class Solution {
2    public List<Integer> majorityElement(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        List <Integer> res = new ArrayList<>();
5        for(int i :nums){
6            map.put(i,map.getOrDefault(i,0)+1);
7        }
8    int n = nums.length / 3;
9    for (int key : map.keySet()) {
10    if (map.get(key) > n) {
11        res.add(key);
12         }
13    }
14return res;
15
16        
17    }
18}