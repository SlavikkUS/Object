package task1;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class tasl2_2 {
    public static void main(String[] args) throws InterruptedException {
        int index = 0;
        int[][] array = {{1, 2, 3, 4, 5}, {6, 7, 8, 9}};
        int[] arr1 = new int[array[0].length];
        int[] arr2 = new int[array[0].length];
        for (int i = 0; i < array[0].length; i++) {
            arr1[i] = array[0][i];
            for (int j = 0; j < array[1].length; j++) {
                arr2[j] = array[1][j];
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        Thread thread = new Thread(() -> {
            atomicInteger.set(Arrays.stream(arr1).reduce((x, y) -> x + y).getAsInt());
        });

        Thread thread1 = new Thread(() -> {
            int number = (int) Arrays.stream(arr2).mapToLong(x -> x).reduce((x, y) -> x + y).getAsLong();
            atomicInteger2.set(number);
        });
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        thread.start();
        thread1.start();
        thread.join();

        thread1.join();
        System.out.println(atomicInteger);
        System.out.println(atomicInteger2);
    }
}
//int[][] multiArray = {{1, 2}, {3, 4, 5}, {6}};
//int totalSize = 0;
//for (int[] row : multiArray) {
//    totalSize += row.length;
//}
//
//int[] flatArray = new int[totalSize];
//int index = 0;
//for (int[] row : multiArray) {
//    for (int element : row) {
//        flatArray[index] = element;
//        index++;
//    }
//}