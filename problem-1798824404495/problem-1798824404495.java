// Last updated: 1/1/2027, 10:56:44 PM
1import java.util.*;
2
3class Solution {
4    public int[] decompressRLElist(int[] nums) {
5        List<Integer> l = new ArrayList<>();
6
7        for(int i = 0; i < nums.length / 2; i++) {
8            int fre = nums[2 * i];
9            int val = nums[2 * i + 1];
10
11            for(int j = 0; j < fre; j++) {
12                l.add(val);
13            }
14        }
15
16        int[] result = new int[l.size()];
17
18        for(int i = 0; i < l.size(); i++) {
19            result[i] = l.get(i);
20        }
21
22        return result;
23    }
24}