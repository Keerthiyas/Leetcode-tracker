// Last updated: 12/28/2026, 12:14:56 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet <Integer> s1 = new HashSet<>();
4        HashSet <Integer> res = new HashSet<>();
5        for(int num : nums1){
6            s1.add(num);
7
8        }
9        for(int n: nums2){
10            if(s1.contains(n)){
11                res.add(n);
12            }
13        }
14        int i =0;
15        int[] ans = new int[res.size()];
16        for(int num: res){
17            ans[i] = num;
18            i++;
19        }
20        return ans ;
21    }
22}