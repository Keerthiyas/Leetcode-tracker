// Last updated: 12/30/2026, 10:21:09 PM
1class Solution {
2    public int findDuplicate(int[] nums) {
3        HashSet<Integer> set = new HashSet<>();
4        int res = -1 ;
5        for(int i :nums){
6            if(set.contains(i)){
7               res = i;
8               break;
9            }
10            set.add(i);
11        }
12        return res;
13    }
14}