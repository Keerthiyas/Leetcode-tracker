// Last updated: 12/28/2026, 11:33:43 AM
1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap <Integer,Integer> map = new HashMap<>();
4        int max = 0;
5        int e = 0;
6        for(int i : nums){
7            map.put(i,map.getOrDefault(i,0)+1);
8        }
9        for(int i :nums){
10            if(map.get(i)>=max){
11                max = map.get(i);
12                e= i;
13
14            }
15        }
16        return e;
17        
18    }
19}