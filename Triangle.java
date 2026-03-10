class Triangle {

    public static int minimumTotal(int[][] tri){
        int n = tri.length;
        int dp[] = new int[n];

        for(int j = 0; j < n; j++){
            dp[j] = tri[n-1][j];
        }

        for(int i = n-2; i >= 0; i--){
            for(int j = 0; j <= i; j++){
                dp[j] = tri[i][j] + Math.min(dp[j], dp[j+1]);
            }
        }

        return dp[0];
    }

    public static void main(String[] args){

        int arr[][] = {
            {2},
            {3,4},
            {6,5,7},
            {4,1,8,3}
        };

        int result = minimumTotal(arr);
        System.out.println("Minimum Path Sum = " + result);
    }
}