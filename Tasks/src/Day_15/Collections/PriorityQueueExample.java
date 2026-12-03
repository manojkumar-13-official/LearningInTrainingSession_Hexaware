package Day_15.Collections;
import java.util.Collections;
import java.util.PriorityQueue;
public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> que= new PriorityQueue( Collections.reverseOrder())  ;
        que.offer(20);
        que.offer(10);
        que.offer(80);
        que.offer(2);
        que.offer(2);
        int k = 3;
        while(k>0) {
            System.out.println(que.poll());
            k--;
        }
    }
}
