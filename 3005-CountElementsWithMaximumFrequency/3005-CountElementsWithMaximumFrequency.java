// Last updated: 12/30/2026, 7:29:49 PM
1class Solution {
2    public int maxFrequencyElements(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        int m = 0;
5        for(int i :nums){
6            map.put(i,map.getOrDefault(i,0)+1);
7        }
8        for(int fre :map.values() ){
9            m= Math.max(m,fre);
10        }
11        int t = 0;
12        for(int fre : map.values()){
13            if(fre == m){
14                t+=fre;
15            }
16        }
17        return t;
18        
19        
20    }
21}