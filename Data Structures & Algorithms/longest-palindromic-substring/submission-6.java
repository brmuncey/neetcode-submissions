class Solution {
    public String longestPalindrome(String s) {
        String res = "";
        for(int i=0; i<s.length(); i++){
            String s1 = find(s, i, i);
            String s2 = find(s, i, i+1);

            if(res.length() < s1.length()) res = s1;
            if(res.length() < s2.length()) res = s2;
        }
        return res;
    }

    private String find(String s, int l, int r){
        String res = "";
        while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)){
            res = s.substring(l, r+1);
            l--;
            r++;
        }
        return res;
    }
}
