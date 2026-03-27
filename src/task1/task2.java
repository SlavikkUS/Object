package task1;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class task2 {
    public static void main(String[] args) throws InterruptedException {
        int[][] array = {{1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}};
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        int[] arr2 = Arrays.stream(array).flatMapToInt(Arrays::stream).toArray();

        Thread thread = new Thread(()-> {
            int sum = Arrays.stream(arr2).sum();
            atomicInteger.set(sum);
        });
        System.out.println(Arrays.toString(arr2));
        thread.start();
        thread.join();
        System.out.println(atomicInteger);
    }
}
