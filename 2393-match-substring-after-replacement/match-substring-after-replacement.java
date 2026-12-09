class Solution {
    public boolean matchReplacement(String s, String sub, char[][] arr) {
        boolean ans = true;

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for(int i = 0; i< arr.length; i++){
            if(!map.containsKey(arr[i][0])){
                map.put(arr[i][0], new HashSet<>());
            }
            map.get(arr[i][0]).add(arr[i][1]);
        }

        int i = 0, j = 0;
        while(i < s.length() && j < sub.length()){
            char a = s.charAt(i);
            char b = sub.charAt(j);
            if(a == b){
                ans = true;
                i++;
                j++;
                continue;
            } else {
                if(map.containsKey(b) && map.get(b).contains(a)){
                    i++;
                    j++;
                    ans = true;
                } else {
                    ans = false;
                    i = i - j + 1;
                    j = 0;
                }
            }
        }

        if(i == s.length() && j != sub.length()){
            return false;
        }

        return ans;
    }
}