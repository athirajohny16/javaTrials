public class HouseRobber {

    public static int rob(int[] nums) {

        int n = nums.length;

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return nums[0];
        }

        int[] dp = new int[n];

        dp[0] = nums[0];

        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {

            dp[i] = Math.max(
                dp[i - 1],
                nums[i] + dp[i - 2]
            );
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 9, 3, 1};

        System.out.println(rob(nums));
    }
}


/*You are a robber planning to rob houses in a street.
Each house has some amount of money.
The rule: You cannot rob two adjacent houses because the security system will be triggered.
Your task is to find the maximum amount of money you can rob without robbing two consecutive houses.

At every house, we have two choices:
1. Rob the current house.
2. Skip the current house.
Let's say we are at house 3 (index 2), which contains 9.

Option 1: Rob this house

If we rob house 3, we cannot rob house 2.
So:
nums[2] + dp[0]
= 9 + 2 = 11

Option 2: Skip this house
If we skip house 3, we keep the maximum money from the previous houses.
= 7

We choose the maximum:

dp[i] = max(dp[i-1], nums[i]+dp[i-2])
This is the most important formula in this problem.
 */