class Solution {
    class Pair {
        int first; // distance
        int second; // node

        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    public int networkDelayTime(int[][] times, int n, int src) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        // Create empty lists
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges
        for (int i = 0; i < times.length; i++) {

            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];

            adj.get(u).add(new int[]{v, w});
        }

        // min heap->
        PriorityQueue<Pair> pq = new PriorityQueue<>(
          (a,b) -> Integer.compare(a.first, b.first)
        );

        ArrayList<Integer> dis = new ArrayList<>(
            Collections.nCopies(n+1, Integer.MAX_VALUE)
        );

        dis.set(src, 0);
        pq.add(new Pair(0, src));

        while(!pq.isEmpty()){
            Pair curr = pq.peek();
            pq.poll();
            int d = curr.first;
            int node = curr.second;

            if(d > dis.get(node) ){
                continue;
            }

            for(int j = 0; j<adj.get(node).size(); j++){

                int neighbour = adj.get(node).get(j)[0];
                int weight = adj.get(node).get(j)[1];

               if( d + weight < dis.get(neighbour) ){
                    dis.set( neighbour, d + weight );

                    pq.add(new Pair(d + weight, neighbour));
                }
            }

        }
        int max = 0;
        for(int i = 1; i <= n; i++){  
            if(dis.get(i) == Integer.MAX_VALUE){
                return -1;
            }
            else{
             max = Math.max(max,dis.get(i));
            }
        }

        return max;
    }
}