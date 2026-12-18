class Solution {    
    int[] dir={-1,0,1,0,-1};
    boolean bound=false;
    int cnt=0;
    public void dfs(int[][] grid,int M,int N,int r,int c){
        grid[r][c]=0;
        cnt++;
        if(r==0||c==0||r==M-1||c==N-1) bound=true;
        for(int i=0;i<4;i++){
            int cr=r+dir[i];
            int cc=c+dir[i+1];
            if(cr>=0 && cr<M && cc>=0 && cc<N && grid[cr][cc]==1){
                dfs(grid,M,N,cr,cc);
            }
        }
    }
    public int numEnclaves(int[][] grid) {
        int M=grid.length;
        int N=grid[0].length;
        int ans=0;
        for(int i=0;i<M;i++){
            for(int j=0;j<N;j++){
                if(grid[i][j]==1){
                    bound=false;
                    cnt=0;
                    dfs(grid,M,N,i,j);
                   if(!bound){
                    ans+=cnt;
                   }
                }
            }
        }
        return ans;
    }
}