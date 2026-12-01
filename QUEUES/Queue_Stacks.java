package QUEUES;

import java.util.Stack;

public class Queue_Stacks {
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static  boolean isEmpty(){
            return s1.isEmpty();
        }

        public static void add(int data){ // time complexity O(n)
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);

            while ((!s2.isEmpty())) {
                s1.push(s2.pop());
            }
        }

        public static int remove(){ // time complexity O(1)
            if(isEmpty()){
                System.out.println("queue empty");
                return -1;
            }
            return s1.pop();
        }
        
        public static int peek(){// time complexity O(1)
            if(isEmpty()){
                System.out.println("queue empty");
                return -1;
            }
            return s1.peek();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        Queue.add(1);
        Queue.add(2);
        Queue.add(3);

        while(!Queue.isEmpty()){
            System.out.println(Queue.peek());
            Queue.remove();
        }
    }
}
