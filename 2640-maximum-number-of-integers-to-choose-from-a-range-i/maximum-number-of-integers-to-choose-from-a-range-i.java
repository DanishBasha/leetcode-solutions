class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        boolean[] b=new boolean[10001];
        for(int k:banned) b[k]=true;
        int sum=0,ans=0;
        for(int i=1;i<=n;i++){
            if(sum+i>maxSum) break;
            if(b[i]) continue;
            sum+=i;
            ans++;
        }
        return ans;
    }
}