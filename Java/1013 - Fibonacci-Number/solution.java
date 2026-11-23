class Solution {
    public int fib(int n) {
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);

        return solve(n, dp);
    }

    private int solve(int n, int dp[]){
        if(n <= 1){
            return n;
        }

        if(dp[n] != -1){
            return dp[n];
        }

        int a1 = solve(n-1, dp);
        int a2 = solve(n-2, dp);

        dp[n] = a1 + a2;

        return dp[n];
    }
}