class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder(s);
        int i = 1;
        while(i < res.length()){
            char a = res.charAt(i-1);
            System.out.println("a = " + a);
            int val = (int)(res.charAt(i) - '0');
            System.out.println("val = " + val);
            res.setCharAt(i, (char)(a + val));
            System.out.println("res = " + res);
            i+=2;
        }
        return res.toString();
    }
}