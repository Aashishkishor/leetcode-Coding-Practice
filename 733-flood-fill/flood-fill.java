class Solution {

    void dfs(int i, int j, int m, int n, int[][] img, int strt, int color, boolean[][] vis){
        if(i<0 || j<0 || i>=m || j>=n || img[i][j]!=strt || vis[i][j])
        return;

        img[i][j]=color;
        vis[i][j]=true;

        dfs(i+1,j,m,n,img,strt,color,vis);
        dfs(i-1,j,m,n,img,strt,color,vis);
        dfs(i,j+1,m,n,img,strt,color,vis);
        dfs(i,j-1,m,n,img,strt,color,vis);

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        
        int m=image.length;
        int n=image[0].length;

        int start=image[sr][sc];

        boolean[][] vis= new boolean[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==sr && j==sc){
                    dfs(i,j,m,n,image,start,color,vis);
                }
            }
        }

        return image;

    }
}