class Solution {
    public int minimumBuckets(String h) {

        if(h.length() < 2){
            return h.charAt(0) == 'H' ? -1 : 0;
        }

        StringBuilder str = new StringBuilder();
        for(int i = 0; i< h.length(); i++){
            str.append(h.charAt(i));
        }

        int i = 0;

        System.out.println(str);
        boolean half = false;

        while(i < str.length()){
            if(str.charAt(i) == 'H'){
                if(i == 0){
                    if(str.charAt(i + 1) == '.'){
                        str.setCharAt(i + 1, 'B');
                        i += 2;
                    } else {
                        half = true;
                        break;
                    }
                } else if(i == str.length() - 1){
                    if(str.charAt(i - 1) == 'B'){
                        i++;
                        continue;
                    } else if(str.charAt(i - 1) == '.'){
                        str.setCharAt(i - 1, 'B');
                    } else {
                        half = true;
                        break;
                    }
                }else{
                    if(str.charAt(i - 1) == 'B'){
                        i++;
                        continue;
                    } else {
                        if(str.charAt(i + 1) == 'H' && str.charAt(i - 1) == '.'){
                            str.setCharAt(i - 1, 'B');
                            i++;
                        } else if(str.charAt(i + 1) == 'H' && str.charAt(i - 1) == 'H'){
                            half = true;
                            break;
                        } else {
                            str.setCharAt(i + 1, 'B');
                            i += 2;
                        }
                    }
                }
            } else {
                i++;
            }
        }

        if(half){
            str = null;
            return -1;
        }

        int ans = 0;
        System.out.println(str);

        for(int j = 0; j < str.length(); j++){
            if(str.charAt(j) == 'B'){
                ans++;
            }
        }

        str = null;
        return ans;
    }
}