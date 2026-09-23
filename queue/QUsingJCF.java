import java.util.*;

public class QUsingJCF {

    public static void main(String args[]) {
        //QueueUsingLL.Queue q = new QueueUsingLL.Queue();
        Queue<Integer> q = new LinkedList<>();
        //OR
        //Queue<Integer> q = new ArrayDeque<>();
        q.add(1); //O(1)
        q.add(2);
        q.add(3);


        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
