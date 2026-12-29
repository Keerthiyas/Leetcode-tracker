// Last updated: 12/29/2026, 7:35:47 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3
4        HashSet<Character> set = new HashSet<>();
5
6        int left = 0;
7        int max = 0;
8
9        for (int right = 0; right < s.length(); right++) {
10
11            char ch = s.charAt(right);
12
13            while (set.contains(ch)) {
14                set.remove(s.charAt(left));
15                left++;
16            }
17
18            set.add(ch);
19
20            max = Math.max(max, right - left + 1);
21        }
22
23        return max;
24    }
25}