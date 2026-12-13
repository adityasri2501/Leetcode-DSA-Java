class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder(s);
        int i = 1;
        while(i < res.length()){
            char a = res.charAt(i-1);
            int val = (int)(res.charAt(i) - '0');
            res.setCharAt(i, (char)(a + val));
            i+=2;
        }
        return res.toString();
    }
}