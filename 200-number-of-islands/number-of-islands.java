class Solution {
    public int numIslands(char[][] grid) {
        int  m=grid.length;
        int n=grid[0].length;
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    count++;
                    Queue<int[]> q=new LinkedList<>();
                    q.add(new int[]{i,j});
                    grid[i][j]='0';
                    while(!q.isEmpty()){
                        int[] current=q.poll();
                        int row=current[0];
                        int col=current[1];
                        if(row+1<m && grid[row+1][col]=='1'){
                            q.add(new int[]{row+1,col});
                            grid[row+1][col]='0';
                        }
                        if(row-1>=0 && grid[row-1][col]=='1'){
                            q.add(new int[]{row-1,col});
                            grid[row-1][col]='0';
                        }
                        if(col+1<n && grid[row][col+1]=='1'){
                            q.add(new int[]{row,col+1});
                            grid[row][col+1]='0';
                        }
                        if(col-1>=0 && grid[row][col-1]=='1'){
                            q.add(new int[]{row,col-1});
                            grid[row][col-1]='0';
                        }
                    }
                }
            }
        }
         return count;
    }
}