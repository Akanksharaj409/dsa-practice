public class Fibonacci {
    public static int fibo(int n, int f[]) { //Memoization(Top Down) - O(N)
        if(n==1 || n==0) {
            return n;
        }
        if(f[n] != 0) { //fibo(n) is already calculated
            return f[n];
        }
        f[n] = fibo(n-1, f)+fibo(n-2, f); //0 1 1 2 3
        return f[n];
    }

    public static int fibTabulation(int n) { //Tabulation(Bottom Up) - O(N)
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n]; //ans
    }

    public static void main(String args[]) {
        int n=6;
        int f[] = new int[n+1];
        //System.out.println(fibo(n, f));
        System.out.println(fibTabulation(n));

    }
}
