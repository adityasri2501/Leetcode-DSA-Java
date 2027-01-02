class Solution {
    public int secondHighest(String s) {
        int digit = -1, ans = -1;
        for(int i = 0; i< s.length(); i++){
            char a = s.charAt(i);
            System.out.println("a = " + a);
            if(Character.isDigit(a)){
                if((a - '0') > digit){
                    ans = digit;
                    digit = (a - '0');
                } else if((a - '0') > ans && digit != (a - '0')){
                    ans = (a - '0');
                }
                System.out.println("digit = " + digit);
                System.out.println("ans = " + ans);
            }
        }
        return ans == digit ? -1 : ans;
    }
}