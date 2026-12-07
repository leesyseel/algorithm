import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Queue<Integer> Q = new ArrayDeque<>();
        for(int i = 1; i <= N; i++){
            Q.add(i);
        }
        
        while(Q.size() > 1){
            Q.poll();
            int tmp = Q.poll();
            Q.add(tmp);
        }
        System.out.println(Q.poll());
    }
}