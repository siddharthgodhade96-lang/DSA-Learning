class Solution {
    public int climbStairs(int n) {
        // Base case
        if (n <= 3) return n;

        int prev1 = 2; // (n=1)
        int prev2 = 1; // (n-2)
        int result = 0;

        for (int i = 3; i <= n; i++) {
            result = prev1 + prev2;
            prev2 = prev1;
            prev1 = result;
        }

        return result;        
    }
}