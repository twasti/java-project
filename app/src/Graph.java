import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Graph {

    public boolean validTree(int n , int[][] edges)
    {
        // Fix 1: Edge count check
       /* if(edges.length != n-1)
        {
            return false;
        }*/

        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            graph.add(new ArrayList<>());
        }

        // Build graph
        for(int[] edge: edges)
        {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        Set<Integer> visited = new HashSet<>();

        // Fix 2: Reverse condition
        if(!dfs(0,-1,graph,visited))
        {
            return false;
        }

        // Check all nodes visited
        return visited.size()==n;
    }

    private boolean dfs(int node,
                        int parent,
                        List<List<Integer>> graph,
                        Set<Integer> visited)
    {
        // Fix 3: Mark visited
        if(visited.contains(node))
        {
            return false;
        }

        visited.add(node);

        for(int neighbour: graph.get(node))
        {
            if(neighbour != parent)
            {
                if(!dfs(neighbour,node,graph,visited))
                {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Graph solution = new Graph();

        int n1=5;
        int [][] edges1 = {{0,1},{0,2},{0,3},{1,4}};

        int n2=5;
        int [][] edges2 = {{0,1},{1,2},{2,3},{1,3},{1,4}};


        solution.validTree(n2,edges2); // false
    }
}