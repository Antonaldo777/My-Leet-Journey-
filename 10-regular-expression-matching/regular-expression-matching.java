class Solution {
    private Boolean[][] memo;
    private String s;
    private String p;
    private int m;
    private int n;
    public boolean isMatch(String s, String p) {
        this.s=s;
        this.p=p;
        this.m=s.length();
        this.n=p.length();
        this.memo=new Boolean[m+1][n+1];
        return dfs(0,0);
    }
    private boolean dfs(int i,int j){
        if(j==n){
            return i==m;
        }
        if(memo[i][j]!=null){
            return memo[i][j];
        }
        boolean fm= i<m && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');
        boolean result;

        if(j+1<n && p.charAt(j+1)=='*'){
            result=dfs(i,j+2)||(fm && dfs(i+1,j));
        }else{
            result=fm && dfs(i+1,j+1);
        }
        memo[i][j]=result;
        return result;
    }
}