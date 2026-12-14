class Solution {
    public int countPyramids(int[][] grid) {
        

        int m = grid.length;
        int n = grid[0].length;

        int[][] mat = new int[m][n];

        for(int i=0; i<m; i++){
            mat[i] = grid[m-i-1].clone();
        }

        int res1 = fun(grid);

        int res2 = fun(mat);

        return res1 + res2;

        
    }

    public int fun(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;

        int res = 0;

        for(int i=1; i<m; i++){
            for(int j=1; j<n-1; j++){
                if(grid[i][j] == 1 && grid[i-1][j] >= 1){
                    grid[i][j] = Math.min(grid[i-1][j + 1], grid[i-1][j-1]) + 1;

                    res += grid[i][j] - 1;
                    
                }

            }
        }

        return res;
    }
}