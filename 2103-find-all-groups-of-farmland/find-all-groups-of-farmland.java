class Solution {
    int[] dir = {-1, 0, 1, 0, -1};
    public void dfs(int[][] land, int num,int R,int C,int cr,int cc){
        if(cr<0 || cr>=R || cc<0 || cc>=C || land[cr][cc]!=1 ) return;
        land[cr][cc]=num;
        for(int i=0;i<4;i++){
            int nx=cr+dir[i];
            int nc=cc+dir[i+1];
            dfs(land,num,R,C,nx,nc);
        }
    }
    public int[][] findFarmland(int[][] land) {
        int R=land.length;
        int C=land[0].length;
        int num=2;
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(land[i][j]==1){
                    dfs(land,num++,R,C,i,j);
                }
            }
        }
        int[][] ans=new int[num-2][4];
        for(int i=0;i<num-2;i++){
            ans[i][0]=Integer.MAX_VALUE;
            ans[i][1]=Integer.MAX_VALUE;
            ans[i][2]=Integer.MIN_VALUE;
            ans[i][3]=Integer.MIN_VALUE;
        }
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(land[i][j]>=2){
                    int idx=land[i][j]-2;
                    ans[idx][0] = Math.min(ans[idx][0], i);
                    ans[idx][1] = Math.min(ans[idx][1], j);
                    ans[idx][2] = Math.max(ans[idx][2], i);
                    ans[idx][3] = Math.max(ans[idx][3], j);
                }
            }       
         }
         return ans;
    }
}