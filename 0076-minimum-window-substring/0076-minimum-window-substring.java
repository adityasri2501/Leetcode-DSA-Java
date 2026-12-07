// class Solution {
//     public String minWindow(String s, String t) {
//         if (t.length() > s.length()) {
//             return "";
//         }

//         HashMap<Character, Integer> map = new HashMap<>();
//         HashMap<Character, Integer> up = new HashMap<>();

//         for (int i = 0; i < t.length(); i++) {
//             map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
//             up.put(t.charAt(i), 0);
//         }

//         String res = "";

//         StringBuilder str = new StringBuilder("");
//         int left = 0, right = 0, formed = 0, minLen = s.length() + 1;
//         boolean end = false;
//         System.out.println("len = " + s.length());

//         while (left < s.length()) {
//             if (formed < map.size() && end == false) {
//                 if (right < s.length()) {
//                     str.append(s.charAt(right));
//                     if (map.containsKey(s.charAt(right))) {
//                         up.put(s.charAt(right), up.get(s.charAt(right)) + 1);
//                         if (up.get(s.charAt(right)) == map.get(s.charAt(right))) {
//                             formed++;
//                         }
//                     }
//                     right++;
//                 } else {
//                     end = true;
//                 }
//             } else {
//                 if (str.length() < minLen && formed == map.size()) {
//                     res = str.toString();
//                     minLen = res.length();
//                     System.out.println("res = " + res);
//                 }
//                 str.deleteCharAt(0);
//                 if (up.containsKey(s.charAt(left))) {
//                     if (up.get(s.charAt(left)) > 0) {
//                         if (up.get(s.charAt(left)) < map.get(s.charAt(left))) {
//                             formed--;
//                         }
//                         up.put(s.charAt(left), up.get(s.charAt(left)) - 1);
//                     }
//                 }
//                 left++;
//             }
//         }

//         if (res.equals("")) {
//             return "";
//         }

//         return res;
//     }
// }

import java.util.HashMap;

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> need = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        HashMap<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;

        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int bestLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need.containsKey(c)) {
                int count = window.getOrDefault(c, 0) + 1;
                window.put(c, count);
                if (count == need.get(c)) {
                    formed++;
                }
            }

            // Shrink window while all required characters are satisfied
            while (left <= right && formed == required) {
                int currentLen = right - left + 1;
                if (currentLen < minLen) {
                    minLen = currentLen;
                    bestLeft = left;
                }

                char leftChar = s.charAt(left);
                if (need.containsKey(leftChar)) {
                    int leftCount = window.get(leftChar);
                    if (leftCount == need.get(leftChar)) {
                        formed--;
                    }
                    window.put(leftChar, leftCount - 1);
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + minLen);
    }
}