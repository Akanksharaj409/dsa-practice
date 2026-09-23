import java.util.*;

public class ClimbingStairs {
    public static int countWays(int n) { //recursion - O(2^n)
        if(n==0) {
            return 1;
        }
        if(n<0) {
            return 0;
        }

        return countWays(n-1)+countWays(n-2);
    }

    public static int waysMemo(int n, int ways[]) { //Memoization - O(n)
            if(n==0) {
                return 1;
            }
            if(n<0) {
                return 0;
            }

            if(ways[n] != -1) { //already calculated
                return ways[n];
            }

            return waysMemo(n-1, ways)+waysMemo(n-2, ways);
    }

    public static int waysTabo(int n) { //tabulation - O(n)
        int dp[] = new int[n+1];
        dp[0] = 1;

        for(int i=1; i<=n; i++) {
            if(i==1) {
                dp[i] = dp[i-1] + 0;
            } else {
                dp[i] = dp[i-1] + dp[i-2];
            }
        }

        return dp[n];
    }

    public static void main(String args[]) {
        int n = 5;
        //System.out.println(countWays(n));
        int ways[] = new int[n+1]; //0 0 0 0
        Arrays.fill(ways, -1); //-1 -1 -1 -1
        //System.out.println(waysMemo(n, ways));
        System.out.println(waysTabo(n));
    }
}
