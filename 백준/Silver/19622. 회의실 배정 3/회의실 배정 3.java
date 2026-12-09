import java.io.*;
import java.util.*;

class Main{ 
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N][3];
        
        for(int i = 0; i < N; i++){
            StringTokenizer stk = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(stk.nextToken());
            arr[i][1] = Integer.parseInt(stk.nextToken());
            arr[i][2] = Integer.parseInt(stk.nextToken());    
        }
        
        int[] dp = new int[N + 1];
        dp[1] = arr[0][2];
        for(int i = 2; i <= N; i++){
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + arr[i - 1][2]);
        }
        System.out.println(dp[N]);
    }
}