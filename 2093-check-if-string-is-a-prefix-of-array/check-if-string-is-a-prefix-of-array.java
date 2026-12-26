class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();

        for(String i : words){
            str.append(i);
            if(str.toString().equals(s)){
                return true;
            }
        }

        return false;
    }
}