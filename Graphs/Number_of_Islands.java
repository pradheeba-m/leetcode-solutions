class Solution {
    /*public void dfs(int row,int col,char[][] grid,int[][] dirs){
        grid[row][col]='0';
        for(int i=0;i<dirs.length;i++){
            int x=row+dirs[i][0],y=col+dirs[i][1];
            if(x>=0 && x<grid.length && y>=0 && y<grid[0].length && grid[x][y]=='1'){
                dfs(x,y,grid,dirs);
            }
        }
    }*/
    public void bfs(int row,int col,char[][] grid,int[][] dirs){
        Queue<int[]> qt=new LinkedList<>();
        qt.add(new int[]{row,col});
        grid[row][col]='0';
        while(!qt.isEmpty()){
            int[] cell=qt.poll();
            int x=cell[0],y=cell[1];
            for(int i=0;i<dirs.length;i++){
                int nx=x+dirs[i][0],ny=y+dirs[i][1];
                if(nx>=0 && ny>=0 && nx<grid.length && ny<grid[0].length && grid[nx][ny]=='1'){
                    qt.add(new int[]{nx,ny});
                    grid[nx][ny]='0';
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m=grid.length,n=grid[0].length,islands=0;
        int[][] dirs={{1,0},{-1,0},{0,1},{0,-1}};
        /*for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    islands++;
                    dfs(i,j,grid,dirs);
                }
            }
        }*/
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    islands++;
                    bfs(i,j,grid,dirs);
                }
            }
        }
        return islands;
    }
}