class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i : bulbs){
            // System.out.println(set.add(i));
            if(!set.add(i)){
                // true mtlb chla gya and false me nikal diye
                set.remove(i);
            }
        }

        if(set.isEmpty()){
            return ans;
        }

        for(int i : set){
            ans.add(i);
            System.out.println(i);
        }

        Collections.sort(ans);

        return ans;
    }
}