// Last updated: 1/1/2027, 9:16:28 PM
1class Solution {
2    public int maximumSetSize(int[] nums1, int[] nums2) {
3        HashSet<Integer> s1 = new HashSet<>();
4        HashSet<Integer> s2 = new HashSet<>();
5        HashSet<Integer> common = new HashSet<>();
6         int n = nums1.length;  
7        for(int x:nums1){
8            s1.add(x);
9        }
10        for(int x:nums2){
11            s2.add(x);
12            if(s1.contains(x)){
13                common.add(x);
14            }
15        }
16        int n1 = s1.size();
17        int n2 = s2.size();
18        int c = common.size();
19
20    return Math.min(n,Math.min(n1-c,n/2)+Math.min(n2-c,n/2)+c);
21
22        
23    }
24}