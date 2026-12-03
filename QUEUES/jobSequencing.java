package QUEUES;

import java.util.*;
public class jobSequencing {
    static class job{
        char id;
        int deadline;
        int profit;

        job(char id, int deadline, int profit){
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        
        job[] jobs = {
            new job('a', 4, 20),
            new job('b', 1, 10),
            new job('c', 1, 40),
            new job('d', 1, 30)
        };

        Arrays.sort(jobs,(a,b) -> b.profit - a.profit);
        Queue<job> q = new LinkedList<>();
        for(job j : jobs){
            q.add(j);
        }
        int maxDeadline = 0;
        for (job j : jobs) {
            maxDeadline = Math.max(maxDeadline, j.deadline);
        }
        char[] slots = new char[maxDeadline + 1];

        int totalProfit = 0;

        while (!q.isEmpty()) {

            job curr = q.remove();

            for (int i = curr.deadline; i >= 1; i--) {

                if (slots[i] == '\0') {

                    slots[i] = curr.id;
                    totalProfit += curr.profit;

                    break;
                }
            }
        }

        System.out.print("Scheduled Jobs: ");

        for (int i = 1; i <= maxDeadline; i++) {
            if (slots[i] != '\0') {
                System.out.print(slots[i] + " ");
            }
        }

        System.out.println("\nMaximum Profit: " + totalProfit);
    }
}
