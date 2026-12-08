import java.util.PriorityQueue;
import java.util.TreeSet;

class Pair implements Comparable<Pair>{

    Integer a;
    Pair(int a){
        this.a = a;
    }

    @Override
    public int compareTo(Pair other){
        return other.a.compareTo(this.a);
    }

    @Override
    public String toString(){
        return (a.toString());
    }
    
}

public class max {
    public static void main(String[] args) {
        // PriorityQueue <Pair> pq = new PriorityQueue<>();
        TreeSet<Pair> ts = new TreeSet<>();
        int arr[] = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        for(int i = 0; i < arr.length; i++){
            Pair p = new Pair(arr[i]);
            ts.add(p);

            if(ts.size() == k){
                Pair max = ts.removeFirst();
                System.out.println(max.a);
            }
        }
    }
}