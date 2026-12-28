// Last updated: 12/28/2026, 11:09:06 AM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        boolean found = false;
5        for(int i : nums){
6            map.put(i,map.getOrDefault(i,0)+1);
7
8        }
9        for(int j : nums){
10           if( map.get(j) >1){
11            found = true;
12           }
13        }
14        return found;
15        
16    }
17}