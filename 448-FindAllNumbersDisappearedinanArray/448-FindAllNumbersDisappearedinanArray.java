// Last updated: 12/29/2026, 9:34:13 AM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        
4        List<Integer> res = new ArrayList<>();
5        HashMap <Integer,Integer> map = new HashMap<>();
6        int n = nums.length;
7        for(int i :nums){
8            map.put(i,map.getOrDefault(i,0)+1);
9        }
10        for(int i = 1;i<=n;i++){
11            if(!map.containsKey(i)){
12                res.add(i);
13            }
14        }
15        return res;
16    }
17}