class Solution {
    static int[] x=
    {-1,1,0,0};static int[] y=
    {0,0,-1,1};

    class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Pair(i, j));
                    grid[i][j] = -2;
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
         
            }
        }

        while(!q.isEmpty() && fresh>0){
            time++;
            int s = q.size();
            while(s>0){
                s--;
                Pair curr = q.peek();
                q.poll();
                int r = curr.row;
                int c = curr.col;
                for(int k = 0; k<4; k++){
                    int row = r + x[k];
                    int col = c + y[k];

                    if(isValid(row,col,n,m) && grid[row][col] == 1){
                        q.add(new Pair(row,col));
                        grid[row][col] = -2;
                        fresh --;
                    }
                }
            }
        }

        if(fresh > 0){
            return -1;
        }

        return time ;

    }

    public static boolean isValid(int i, int j, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m) {
            return false;
        }
        return true;
    }
}