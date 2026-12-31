// Last updated: 31/12/2026, 14:13:34
1class Solution {
2    public int countSubstrings(String s) {
3
4        int count = 0;
5
6        for(int i = 0; i < s.length(); i++) {
7
8            int left = i;
9            int right = i;
10
11            while(left >= 0 && right < s.length() &&
12                  s.charAt(left) == s.charAt(right)) {
13
14                count++;
15                left--;
16                right++;
17            }
18
19            left = i;
20            right = i + 1;
21
22            while(left >= 0 && right < s.length() &&
23                  s.charAt(left) == s.charAt(right)) {
24
25                count++;
26                left--;
27                right++;
28            }
29        }
30
31        return count;
32    }
33}