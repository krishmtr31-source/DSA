class Solution {
    class Pair {
        int first; // effort 
        int second; // row
        int third; // col

        Pair(int first, int second, int third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }
    }

    public static int[] x = { -1, 1, 0, 0 };
    public static int[] y = { 0, 0, -1, 1 };

    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n; i++) { //matrix with all the entries are infinite 
            ArrayList<Integer> t = new ArrayList<>(
                    Collections.nCopies(m, Integer.MAX_VALUE));
            res.add(t);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.first, b.first));

        res.get(0).set(0, 0);
        pq.add(new Pair(0, 0, 0));
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int dis = curr.first;
            int row = curr.second;
            int col = curr.third;

            if (row == n - 1 && col == m - 1) {
                return dis;
            }

            if (dis > res.get(row).get(col)) {
                continue;
            }

            for (int k = 0; k < 4; k++) {
                int r = row + x[k];
                int c = col + y[k];

                if (!isValid(r, c, n, m)) {
                    continue;
                }
                int absdiff = Math.abs(heights[row][col] - heights[r][c]);
                int newwt = Math.max(absdiff, dis);

                if (newwt < res.get(r).get(c)) {
                    res.get(r).set(c, newwt);
                    pq.add(new Pair(newwt, r, c));
                }
            }
        }

        return res.get(n - 1).get(m - 1);

    }

    public boolean isValid(int i, int j, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m) {
            return false;
        }
        return true;
    }
}