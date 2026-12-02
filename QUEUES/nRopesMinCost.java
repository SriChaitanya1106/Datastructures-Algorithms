package QUEUES;

import java.util.*;
public class nRopesMinCost {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(4);
        pq.add(3);
        pq.add(2);
        pq.add(6);
        int cost = 0;
        while(pq.size() != 1){
            int num1 = pq.remove();
            int num2 = pq.remove();
            int sum = num1 + num2;
            cost += sum;
            pq.add(sum);
        }
        System.out.println(cost);
    }
}
