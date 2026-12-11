class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n > m) return false;

        int i = 0;
        int j = 0;

        while(j < m) {
            if(i == n) return true;
            if(s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            }else{
                j++;
            }
        }
        return i == n;
    }
}