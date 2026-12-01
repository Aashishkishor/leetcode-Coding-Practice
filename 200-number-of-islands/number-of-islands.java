class Solution {

    void dfs(int i, int j, int m, int n, char[][] grid, boolean[][] vis){

        if(i>=m || j>=n || i<0 || j<0 || grid[i][j]=='0' || vis[i][j])
        return;

        vis[i][j]=true;

        dfs(i+1,j,m,n,grid,vis);
        dfs(i-1,j,m,n,grid,vis);
        dfs(i,j-1,m,n,grid,vis);
        dfs(i,j+1,m,n,grid,vis);


    }
    public int numIslands(char[][] grid) {

        int m=grid.length;
        int n=grid[0].length;

        boolean[][] vis= new boolean[m][n];

        int isLand=0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    dfs(i,j,m,n,grid,vis);
                    isLand++;
                }
            }
        }
        return isLand;
    }
}