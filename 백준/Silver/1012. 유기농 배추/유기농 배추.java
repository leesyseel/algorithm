import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        StringTokenizer stk;
        
        while(T-- > 0){
            stk = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(stk.nextToken());
            int N = Integer.parseInt(stk.nextToken());
            int K = Integer.parseInt(stk.nextToken());
            boolean[][] board = new boolean[N][M];
            
            while(K-- > 0){
                stk = new StringTokenizer(br.readLine());
                int c = Integer.parseInt(stk.nextToken());
                int r = Integer.parseInt(stk.nextToken());
                board[r][c] = true;
            }
            
            int answer = 0;
            int[][] dx = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
            for(int i = 0; i < N; i++){
                for(int j = 0; j < M; j++){
                    if(board[i][j]){
                        answer++;
                        Queue<int[]> Q = new ArrayDeque<>();
                        Q.add(new int[] {i, j});
                        board[i][j] = false;
                        
                        while(!Q.isEmpty()){
                            int[] tmp = Q.poll();
                            for(int d = 0; d < 4; d++){
                                int nr = tmp[0] + dx[d][0];
                                int nc = tmp[1] + dx[d][1];
                                
                                if(nr < 0 || nr >= N || nc < 0 || nc >= M || !board[nr][nc]) continue;
                                Q.add(new int[] {nr, nc});
                                board[nr][nc] = false;
                            }
                        }
                    }
                }
            }
            
            sb.append(answer).append("\n");
        }
        System.out.println(sb);
    }
}