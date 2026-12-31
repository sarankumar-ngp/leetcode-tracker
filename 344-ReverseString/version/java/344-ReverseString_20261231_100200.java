// Last updated: 31/12/2026, 10:02:00
1class Solution {
2    public void reverseString(char[] s) {
3
4        int j = s.length - 1;
5
6        for(int i = 0; i < s.length / 2; i++) {
7
8            char temp = s[i];
9            s[i] = s[j];
10            s[j] = temp;
11
12            j--;
13        }
14    }
15}