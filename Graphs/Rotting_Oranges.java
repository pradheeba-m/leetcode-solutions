class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length,n=grid[0].length,minutes=-1,countFreshOranges=0;
        int[][] dirs={{1,0},{-1,0},{0,1},{0,-1}};
        Queue<int[]> qt=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    countFreshOranges++;
                }
                if(grid[i][j]==2){
                    qt.add(new int[]{i,j});
                }
            }
        }
        if(countFreshOranges==0){
            return 0;
        }
        if(qt.isEmpty()){
            return -1;
        }
        while(!qt.isEmpty()){
            int size=qt.size();
            for(int i=0;i<size;i++){
                int[] cell=qt.poll();
                int x=cell[0],y=cell[1];
                for(int j=0;j<dirs.length;j++){
                    int nx=x+dirs[j][0],ny=y+dirs[j][1];
                    if(nx>=0 && ny>=0 && nx<m && ny<n && grid[nx][ny]==1){
                        countFreshOranges--;
                        grid[nx][ny]=2;
                        qt.add(new int[]{nx,ny});
                    }
                }
            }
            minutes++;
        }
        return countFreshOranges==0?minutes:-1;
    }
}