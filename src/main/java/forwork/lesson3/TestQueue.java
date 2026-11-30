package forwork.lesson3;

import java.util.*;

public class TestQueue {
    public static void main(String[] args){
    Queue queue = new LinkedList();
    queue.add("Миша");
    queue.add("Петя");
    queue.add("Катя");
    queue.add("Игорь");
    int k = 2;
    int service = 10;
    int m = 15;
    queue.remove();

    System.out.println(queue);

    }

}
