class Solution {
    public boolean isBipartite(int[][] graph) {
        
        int n = graph.length;
        int[] colors = new int[n];
        Arrays.fill(colors, -1);

        for(int i = 0; i<n; i++){
            if(colors[i] == -1){
                dfs(graph, i, 0, colors);
            }
        }

        return res;
    
    }

    boolean res = true; // in present the graph is bipartite

    public void dfs(int[][] graph, int node, int c, int[] colors){
        colors[node] = c;

        for(int j = 0; j < graph[node].length; j++){
            int neighbour = graph[node][j];

            if(colors[neighbour] == -1){
                dfs(graph, neighbour, 1-c, colors);
            }

            else if(colors[neighbour] == c){
                res = false;
            }
        }

        return;
    }
}
























//  int n = graph.length;
//         int[] colors = new int[n];
//         Arrays.fill(colors, -1); // in the colors array all the element initialize with -1 

//         for (int i = 0; i < n; i++) {
//             if (colors[i] == -1) {
//                 dfs(graph, i, 0, colors);
//             }
//         }

//         return res;


// boolean res = true;

//     public void dfs(int[][] graph, int node, int c, int[] colors) {
//         colors[node] = c;

//         for (int j = 0; j < graph[node].length; j++) {
//             int neighbour = graph[node][j];

//             if (colors[neighbour] == -1) {
//                 dfs(graph, neighbour, 1 - c, colors);
//             }

//             else if ( colors[neighbour] == c) {
//                 res = false;
//             }

//         }

//         return;
