class Solution {
    public List<String> construct(char[][] grid){
        List<String> temp=new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            temp.add(new String(grid[i]));
        }
        return temp;
    }
    public boolean isSafe(int row,int col,char[][] grid){
        for(int i=0;i<row;i++){
            if(grid[i][col]=='Q'){
                return false;
            }
        }
        int minLeft=Math.min(row,col);
        for(int i=1;i<=minLeft;i++){
            if(grid[row-i][col-i]=='Q'){
                return false;
            }
        }
        int rightboxes=grid.length-col-1,minRight=Math.min(row,rightboxes);
        for(int i=1;i<=minRight;i++){
            if(grid[row-i][col+i]=='Q'){
                return false;
            }
        }
        return true;
    }
    public void NQueens(int row,int n,char[][] grid,List<List<String>> ans){
        if(row==n){
            ans.add(construct(grid));
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row,col,grid)){
                grid[row][col]='Q';
                NQueens(row+1,n,grid,ans);
                grid[row][col]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] grid=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]='.';
            }
        }
        NQueens(0,n,grid,ans);
        return ans;
    }
}