import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine());
        
        int idx = 1;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < N; i++){
            int tmp = Integer.parseInt(br.readLine());
            
            while(idx <= tmp){
                stack.push(idx++);
                sb.append("+\n");
            }
            
            if (!stack.isEmpty() && stack.peek() == tmp) {
                stack.pop();
                sb.append("-\n");
            } else {
                System.out.println("NO");
                return;
            } 
        }
        System.out.println(sb);
    }
}