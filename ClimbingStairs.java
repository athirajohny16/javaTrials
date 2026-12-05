public class ClimbingStairs {

    public static int climbStairs(int n) {

        int dp[] = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];

        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println(climbStairs(n));
    }
}

/*You are climbing a staircase with n steps.

You can climb either:
- 1 step at a time.
- 2 steps at a time.
Find the total number of distinct ways to reach the top.

Imagine you want to reach step 3.
How can you reach step 3?

There are only two possibilities:
1. You come from step 2 by taking 1 step.
2. You come from step 1 by taking 2 steps.
Ways to reach step 3 = Ways to reach step 2 + Ways to reach step 1
Mathematically:
dp[n] = dp[n-1] + dp[n-2]

 */
