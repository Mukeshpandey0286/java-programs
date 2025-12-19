package Graph;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        // Create the graph
        graph g = new graph();
        int V = 5;
        ArrayList<ArrayList<Integer>> am = new ArrayList<ArrayList<Integer>>(V);

        for (int i = 0; i < V; i++)
            am.add(new ArrayList<Integer>());

        // Add edges
        g.addEdge(am, 0, 1);
        g.addEdge(am, 0, 2);
        g.addEdge(am, 0, 3);
        g.addEdge(am, 1, 2);

        printGraph(am);

        ArrayList<Integer> bfs = g.bfs(am, V);

        System.out.println(bfs);

    }

    // Print the graph
    static void printGraph(ArrayList<ArrayList<Integer>> am) {
        for (int i = 0; i < am.size(); i++) {
            System.out.println("\nVertex " + i + ":");
            for (int j = 0; j < am.get(i).size(); j++) {
                System.out.print(" -> " + am.get(i).get(j));
            }
            System.out.println();
        }
    }
}
