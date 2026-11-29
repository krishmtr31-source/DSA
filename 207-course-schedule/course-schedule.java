class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            ans.add(new ArrayList<>());
        }

        int[] Indegree = new int[numCourses]; // numCourses length ka 

        // adjacency list
        for (int i = 0; i < prerequisites.length; i++) {
            int src = prerequisites[i][0];
            int des = prerequisites[i][1];

            ans.get(src).add(des);
            Indegree[des]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (Indegree[i] == 0) {
                q.add(i);
            }
        }
        int count = 0;

        while (!q.isEmpty()) {
            int node = q.peek();
            q.poll();
            count ++;

            for (int j = 0; j < ans.get(node).size(); j++) {
                int neighbour = ans.get(node).get(j);
                Indegree[neighbour]--;

                if (Indegree[neighbour] == 0) {
                    q.add(neighbour);
                }

            }
        }

        return count == numCourses;

    }
}