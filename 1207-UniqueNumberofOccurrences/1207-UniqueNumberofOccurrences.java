// Last updated: 12/30/2026, 3:18:57 PM
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        HashSet<Integer> set = new HashSet<>();
5
6        for (int i : arr) {
7            map.put(i, map.getOrDefault(i, 0) + 1);
8        }
9        for (int freq : map.values()) {
10
11           if(set.contains(freq)){
12            return false;
13           }
14           set.add(freq);
15
16        }
17
18        return true;
19        
20    }
21}