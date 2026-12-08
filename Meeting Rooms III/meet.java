import java.util.ArrayList;
import java.util.HashMap;

public class meet {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map_in = new HashMap<>(), map_out = new HashMap<>();
        int n = 2;
        int []count = new int[n];
        int [][]meet = {
            {0,10},
            {1,5},
            {2,7},
            {3,4},
        };
        int time = meet[0][1];
        for(int i = 0; i < meet.length; i++){
            map_in.put(meet[i][0], meet[i][1]);
        }
        System.out.println(map_in);
        for(int i = 0, j = 0; i < time; i++){
            if(map_in.containsKey(i)){
                time = Math.max(time, map_in.get(i));
                if(j < n){
                    map_out.put(map_in.get(i), j);
                    count[j]++;
                    j++;
                }
            } else if (map_out.containsKey(i)){
                j = map_out.get(i);
                map_out.remove(i);
                System.out.println(j);
            }
        }
        System.out.println(map_out);
    }
}
