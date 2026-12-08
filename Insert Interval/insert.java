import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class insert {
    public static void main(String[] args) {
        int [][]arr = {
            {1,3},
            {6,9}
        };
        int [] new_int = {2,5};

        int [][] new_arr = new int[arr.length + 1][2];
        for(int i = 0; i < arr.length; i++){
            new_arr[i][0] = arr[i][0];
            new_arr[i][1] = arr[i][1];
        }
        new_arr[arr.length][0] = new_int[0];
        new_arr[arr.length][1] = new_int[1];

        System.out.println(Arrays.toString(new_arr));

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int start = new_arr[0][0], prev = new_arr[0][1];
        for(int i = 0; i<new_arr.length; i++){
            int current = new_arr[i][0];
            if(current <= prev){
                prev = Math.max(prev, arr[i][1]);
            } else {
                list.add(new ArrayList<>(List.of(start, prev)));
                start = new_arr[i][0];
                prev = new_arr[i][1];
            }
        }
        list.add(new ArrayList<>(List.of(start, prev)));
        System.out.println(list);
        
    }   
}
