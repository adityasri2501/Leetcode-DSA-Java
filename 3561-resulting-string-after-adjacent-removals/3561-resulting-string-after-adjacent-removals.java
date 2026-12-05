class Solution {
    public String resultingString(String s) {
        ArrayDeque <Character> stack = new ArrayDeque<>();
        int i = 1;
        stack.push(s.charAt(0));
        StringBuilder ans = new StringBuilder();

        while(i < s.length()){
            // System.out.println("i = " + i);
            // System.out.println("s.charAt(" + i + ") = " + s.charAt(i));
            // System.out.println("s.charAt(" + (i + 1) + ") = " + s.charAt(i + 1));
            // System.out.println("(int)s.charAt(" + i + ") = " + (int) s.charAt(i));
            // System.out.println("(int)s.charAt(" + (i + 1) + ") = " + (int) s.charAt(i + 1));
            // if((s.charAt(i) == 'a' && s.charAt(i + 1) == 'z') || (s.charAt(i) == 'z' && s.charAt(i + 1) == 'a')){
            //     System.out.println("Inside if");
            //     i += 2;
            // } else if((int)(s.charAt(i) + 1) == (int) s.charAt(i+1) || (int)(s.charAt(i) - 1) == (int) s.charAt(i+1)){
            //     System.out.println("Inside else if");
            //     i +=2;
            // } else {
            //     System.out.println("Inside else");
            //     ans.append(s.charAt(i));
            //     i++;
            // }
            // System.out.println("ans = " + ans);
            // System.out.println("==================================================================================");

            int pres = s.charAt(i);
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
            } else if(pres + 1 == (int)(stack.peek()) || pres - 1 == (int)(stack.peek())){
                stack.pop();
            } else if((s.charAt(i) == 'a' && stack.peek() == 'z') || (s.charAt(i) == 'z' && stack.peek() == 'a')){
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
            i++;
        }

        while(!stack.isEmpty()){
            ans.insert(0,stack.pop());
        }

        return ans.toString();
    }
}