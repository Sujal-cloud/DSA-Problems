class Solution {
    static void dfs(int[][] land, int row, int col, int[] bounds) {
        if(row < 0 || row >= land.length
        || col < 0 || col >= land[0].length
        || land[row][col] == 0) {
            return;
        }

        bounds[0] = Math.min(bounds[0], row);
        bounds[1] = Math.min(bounds[1], col);
        bounds[2] = Math.max(bounds[2], row);
        bounds[3] = Math.max(bounds[3], col);


        land[row][col] = 0;

        dfs(land, row+1, col, bounds);
        dfs(land, row-1, col, bounds);
        dfs(land, row, col+1, bounds);
        dfs(land, row, col-1, bounds);
    }
    public int[][] findFarmland(int[][] land) {
        List<int[]> res = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(land[i][j] == 1) {                    
                    int minRow = Integer.MAX_VALUE;
                    int minCol = Integer.MAX_VALUE;
                    int maxRow = Integer.MIN_VALUE;
                    int maxCol = Integer.MIN_VALUE;

                    int[] bounds = {minRow, minCol, maxRow, maxCol};

                    dfs(land, i, j, bounds);

                    res.add(bounds);
                }
            }
        }
        int[][] ans = new int[res.size()][4];

        for(int i = 0; i < res.size(); i++) {
            for(int j = 0; j < 4; j++) {
                ans[i][j] = res.get(i)[j];
            }
        }
        return ans;
    }
}