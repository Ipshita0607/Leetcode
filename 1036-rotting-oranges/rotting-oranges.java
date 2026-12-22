class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]>q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if (fresh == 0){
            return 0;
        }
        int minutes=0;
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        while(!q.isEmpty()){
            int size=q.size();
            boolean rotten=false;
            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int row=curr[0];
                int col=curr[1];
                for(int j=0;j<4;j++){
                    int newrow=row+delrow[j];
                    int newcol=col+delcol[j];
                    if(newrow>=0 && newrow<m && newcol>=0 && newcol<n&& grid[newrow][newcol]==1){
                        grid[newrow][newcol]=2;
                        fresh--;
                        q.add(new int[]{newrow,newcol});
                        rotten=true;
                    }
                }
            }
            if(rotten){
                minutes++;
            }
        }
        if(fresh==0){
            return minutes;
        }
        return -1;
    }
}