class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        Queue<int []>q=new LinkedList<>();
        int[][] dist=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                    dist[i][j]=0;
                }else{
                    dist[i][j]=-1;
                }
            }
        }
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        while(!q.isEmpty()){
            int[] curr=q.poll();
            int row=curr[0];
            int col=curr[1];
            for(int i=0;i<4;i++){
                int newrow = row+delrow[i];
                int newcol=col+delcol[i];
                if(newrow>=0 && newrow<m && newcol>=0 && newcol<n && dist[newrow][newcol]==-1){
                    dist[newrow][newcol]=dist[row][col]+1;
                    q.add(new int[]{newrow,newcol});
                }
            }
        }
        return dist;
    }
}