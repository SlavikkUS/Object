package task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class task2_3 {
    public static void main(String[] args) throws InterruptedException {
        int[][] array = {{1, 2, 3}, {2, 3, 4}, {4, 1, 2}};
        AtomicInteger atomicInteger = new AtomicInteger();
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            int[] current = array[i];
            System.out.println(Arrays.toString(current));
            Thread thread = new Thread(() -> {
                int sum = findSum(current);
                atomicInteger.set(atomicInteger.get() + sum);
            });
            thread.start();
            list.add(thread);
        }
        list.forEach(thread -> {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        System.out.println(atomicInteger);

    }

    public static int findSum(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        return sum;
    }
}
