class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int src = edges[i][0];
            int des = edges[i][1];

            adj.get(src).add(des);
            adj.get(des).add(src);
        }
        return  dfs(adj, source, destination, visited);
        
    }

    public boolean dfs(ArrayList<ArrayList<Integer>> adj, int node,
            int destination, boolean[] visited) {
        

        if(node == destination){
            return true;
        }
        visited[node] = true;

        for (int j = 0; j < adj.get(node).size(); j++) {
            int neighbour = adj.get(node).get(j);

             if (visited[neighbour] == false) {

                if (dfs(adj, neighbour, destination, visited)) {
                    return true;
                }
            }
        }

        return false;

    }
}