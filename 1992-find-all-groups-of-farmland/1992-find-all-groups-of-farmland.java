class Solution {
    static void dfs(int[][] land, int row, int col, List<Integer> path) {
        if(row < 0 || row >= land.length
        || col < 0 || col >= land[0].length
        || land[row][col] == 0) {
            return;
        }

        path.add(row);
        path.add(col);

        land[row][col] = 0;

        dfs(land, row+1, col, path);
        dfs(land, row-1, col, path);
        dfs(land, row, col+1, path);
        dfs(land, row, col-1, path);
    }
    public int[][] findFarmland(int[][] land) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(land[i][j] == 1) {
                    List<Integer> path = new ArrayList<>();
                    dfs(land, i, j, path);

                    int minRow = Integer.MAX_VALUE;
                    int minCol = Integer.MAX_VALUE;
                    int maxRow = Integer.MIN_VALUE;
                    int maxCol = Integer.MIN_VALUE;

                    for(int k=0; k<path.size(); k+=2) {
                        int r = path.get(k);
                        int c = path.get(k+1);

                        minRow = Math.min(minRow, r);
                        minCol = Math.min(minCol, c);

                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);
                    }
                    res.add(new ArrayList<>(Arrays.asList(minRow, minCol, maxRow, maxCol)));
                }
            }
        }
        int[][] ans = new int[res.size()][4];

        for(int i = 0; i < res.size(); i++) {
            for(int j = 0; j < 4; j++) {
                ans[i][j] = res.get(i).get(j);
            }
        }
        return ans;
    }
}