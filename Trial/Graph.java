package Trial;

import java.util.ArrayList;
import java.util.Arrays;

public class Graph{
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int N = 5;

        for (int i = 0; i <= N; ++i)
            adj.add(new ArrayList<>());

        int[][] E = {
                { 1, 4 },
                { 1, 5 },
                { 4, 2 },
                { 4, 3 },
                { 3, 5 },
                { 5, 2 }
            };

        for (int i = 0; i < E.length; ++i) {
            int node1 = E[i][0], node2 = E[i][1];
            //            1    ----------------  4

            adj.get(node1).add(node2);
            adj.get(node2).add(node1);
        }

        for (int i = 0; i <= N; ++i) {
            System.out.print(i + " -> ");
            System.out.println(adj.get(i));
        }


        int [][] mat = new int[N+1][N+1];

        for(int i = 0; i< E.length; i++){
            int val1 = E[i][0], val2 = E[i][1];
            mat[val1][val2] = 1;
            mat[val2][val1] = 1;
        }
        

        for(int i = 0; i< mat.length; i++){
            for(int j = 0; j< mat[i].length; j++){
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        // System.out.println(Arrays.deepToString(mat));
    }
}