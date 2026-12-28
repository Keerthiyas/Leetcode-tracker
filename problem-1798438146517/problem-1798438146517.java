// Last updated: 12/28/2026, 11:39:06 AM
1class Solution {
2    public int singleNumber(int[] nums) {
3        HashMap <Integer,Integer> map = new HashMap<>();
4        int elem = 0;
5        for(int i :nums){
6            map.put(i,map.getOrDefault(i,0)+1);
7
8        }
9        for(int i :nums){
10            if(map.get (i) == 1){
11                elem = i;
12            }
13        }
14        return elem;
15    }
16}