import java.util.Arrays;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.TreeSet;

class Pair implements Comparable<Pair>{

    Integer value, index;

    Pair(int value, int index){
        this.value = value;
        this.index = index;
    }

    @Override
    public int compareTo(Pair other){
        if(this.value == other.value){
            return this.index.compareTo(other.index);
        }
        return this.value.compareTo(other.value);
    }

}

public class min_median {
    public static void main(String[] args) {
        int arr[] = {1,3,-1,-3,5,3,6,7};
        int n = arr.length;
        int k = 3, j = 0;
        int [] ans = new int[n - k + 1];
        
        TreeSet<Pair> ts = new TreeSet<>();

        for(int i = 0; i< arr.length; i++){
            Pair p = new Pair(arr[i], i);
            ts.add(p);

            if(ts.size() == k){

            }

        }

        System.out.println(ts.toString());
        System.out.println(Arrays.toString(ans));



        ts.
    }
}
