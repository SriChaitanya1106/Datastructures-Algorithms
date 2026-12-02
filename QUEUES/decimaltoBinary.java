package QUEUES;
import java.util.*;

public class decimaltoBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        Queue<String> q = new ArrayDeque<>();

        q.add("1");

        for(int i = 1; i <= N; i++) {

            String curr = q.remove();

            System.out.print(curr + " ");

            q.add(curr + "0");
            q.add(curr + "1");
        }
        sc.close();
    }
}
